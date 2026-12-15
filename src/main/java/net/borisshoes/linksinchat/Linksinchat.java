package net.borisshoes.linksinchat;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.permission.v1.PermissionPredicates;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.PermissionLevel;
import net.minecraft.world.scores.Team;
import net.minecraft.world.scores.TeamColor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.net.URI;
import java.net.URISyntaxException;

import static net.minecraft.commands.Commands.argument;
import static net.minecraft.commands.Commands.literal;
import static net.minecraft.commands.arguments.MessageArgument.getMessage;
import static net.minecraft.commands.arguments.MessageArgument.message;

public class Linksinchat implements ModInitializer {
   public static final Logger LOGGER = LogManager.getLogger("Links In Chat");
   public static final String MOD_ID = "linksinchat";

   @Override
   public void onInitialize(){
      LOGGER.info("Loading Links In Chat!");
      
      CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, registrationEnvironment) -> registerCommands(dispatcher));
   }

   public static void registerCommands(CommandDispatcher<CommandSourceStack> dispatcher){
      dispatcher.register(literal("link")
            .requires(PermissionPredicates.require(Identifier.fromNamespaceAndPath(MOD_ID, "link"), PermissionLevel.ALL))
            .then(argument("message", message())
                  .executes(ctx -> broadcast(ctx.getSource(), getMessage(ctx, "message").getString())))
      );
      dispatcher.register(literal("linkwhisper")
            .requires(PermissionPredicates.require(Identifier.fromNamespaceAndPath(MOD_ID, "linkwhisper"), PermissionLevel.ALL))
            .then(argument("player", EntityArgument.player())
                  .then(argument("message", message())
                        .executes(ctx -> whisper(ctx.getSource(), getMessage(ctx, "message").getString(), EntityArgument.getPlayer(ctx, "player")))))
      );
   }

   public static int broadcast(CommandSourceStack source, String message){
      try{
         final Component error = Component.literal("Invalid Link").withStyle(ChatFormatting.RED, ChatFormatting.ITALIC);
         ServerPlayer player = source.getPlayer();
         
         URI uri;
         try{
            uri = ensureHttpsAndValidate(message);
            if(uri == null) throw new RuntimeException();
         }catch(Exception e){
            source.sendFailure(error);
            return -1;
         }
         
         TeamColor playerColor = TeamColor.WHITE;
         if(player != null && player.getTeam() != null){
            playerColor = player.getTeam().getColor().orElse(TeamColor.WHITE);
         }
         
         final Component announceText = Component.literal("")
               .append(Component.literal(source.getTextName()).withColor(playerColor.textColor()).withStyle())
               .append(Component.literal(" has a link to share!").withStyle());
         URI finalUri = uri;
         final Component text = Component.literal(message).withStyle(s ->
               s.withClickEvent(new ClickEvent.OpenUrl(finalUri))
                     .withHoverEvent(new HoverEvent.ShowText(Component.literal("Click to Open Link!")))
                     .withColor(ChatFormatting.BLUE).withUnderlined(true));
         
         source.getServer().getPlayerList().broadcastSystemMessage(announceText, false);
         source.getServer().getPlayerList().broadcastSystemMessage(text, false);
         return Command.SINGLE_SUCCESS; // Success
      }catch(Exception e){
         e.printStackTrace();
         return 0;
      }
   }
   
   public static int whisper(CommandSourceStack source, String message, ServerPlayer target) throws CommandSyntaxException{
      try{
         ServerPlayer player = source.getPlayer();
         
         URI uri;
         try{
            uri = ensureHttpsAndValidate(message);
            if(uri == null) throw new RuntimeException();
         }catch(Exception e){
            final Component error = Component.literal("Invalid Link").withStyle(ChatFormatting.RED, ChatFormatting.ITALIC);
            source.sendFailure(error);
            return -1;
         }
         
         Team abstractTeam = player == null ? null : player.getTeam();
         TeamColor playerColor = abstractTeam != null ? abstractTeam.getColor().orElse(TeamColor.WHITE) : TeamColor.WHITE;
         
         if(player != null && !player.equals(target)){
            Team targetTeam = target.getTeam();
            TeamColor targetColor = targetTeam != null ? targetTeam.getColor().orElse(TeamColor.WHITE) : TeamColor.WHITE;
            final Component senderText = Component.literal("")
                  .append(Component.literal("You whisper a link to ").withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC))
                  .append(Component.literal(target.getName().getString()).withColor(targetColor.textColor()).withStyle(ChatFormatting.ITALIC));
            
            final Component senderLink = Component.literal(message).withStyle(s ->
                  s.withClickEvent(new ClickEvent.OpenUrl(uri))
                        .withHoverEvent(new HoverEvent.ShowText(Component.literal("Click to Open Link!")))
                        .withColor(ChatFormatting.BLUE).withItalic(true));
            player.sendSystemMessage(senderText);
            player.sendSystemMessage(senderLink);
         }
         
         final Component announceText = Component.literal("")
               .append(Component.literal(source.getTextName()).withColor(playerColor.textColor()).withStyle(ChatFormatting.ITALIC))
               .append(Component.literal(" whispers a link to you!").withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC));
         final Component text = Component.literal(message).withStyle(s ->
               s.withClickEvent(new ClickEvent.OpenUrl(uri))
                     .withHoverEvent(new HoverEvent.ShowText(Component.literal("Click to Open Link!")))
                     .withColor(ChatFormatting.BLUE).withItalic(true).withUnderlined(true));
         
         target.sendSystemMessage(announceText);
         target.sendSystemMessage(text);
         return Command.SINGLE_SUCCESS; // Success
      }catch(Exception e){
         e.printStackTrace();
         return 0;
      }
   }
   
   public static URI ensureHttpsAndValidate(String input){
      if(input == null) return null;
      String urlStr = input.trim();
      if(urlStr.isEmpty()) return null;
      if(!urlStr.matches("^[a-zA-Z][a-zA-Z0-9+.-]*://.*$")){
         urlStr = "https://" + urlStr;
      }
      try{
         URI uri = new URI(urlStr);
         String scheme = uri.getScheme();
         if(scheme == null) return null;
         if(!scheme.equalsIgnoreCase("http") && !scheme.equalsIgnoreCase("https")) return null;
         String host = uri.getHost();
         if(host == null || host.isEmpty()) return null;
         return uri;
      }catch(URISyntaxException e){
         return null;
      }
   }
}
