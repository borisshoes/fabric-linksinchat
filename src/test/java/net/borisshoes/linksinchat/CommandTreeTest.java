package net.borisshoes.linksinchat;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.minecraft.SharedConstants;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.ParseBox;
import net.minecraft.commands.SuggestionBox;
import net.minecraft.server.Bootstrap;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static net.minecraft.commands.Commands.argument;
import static net.minecraft.commands.Commands.literal;
import static org.junit.jupiter.api.Assertions.*;

class CommandTreeTest {

   @BeforeAll
   static void bootstrap(){
      SharedConstants.tryDetectVersion();
      Bootstrap.bootStrap();
   }

   private static CommandDispatcher<CommandSourceStack> registered(){
      CommandDispatcher<CommandSourceStack> dispatcher = new CommandDispatcher<>();
      Linksinchat.registerCommands(dispatcher);
      return dispatcher;
   }

   @Test
   void registersBothCommands(){
      CommandDispatcher<CommandSourceStack> dispatcher = registered();
      assertNotNull(dispatcher.getRoot().getChild("link"));
      assertNotNull(dispatcher.getRoot().getChild("linkwhisper"));
   }

   @Test
   void commandTreeConvertsLikeAtServerStartup(){
      // The Commands constructor runs both conversions when the server starts, and they throw for Brigadier
      // argument types, plain requirement lambdas and suggestion providers that cannot be serialized
      CommandDispatcher<CommandSourceStack> dispatcher = registered();
      assertDoesNotThrow(() -> SuggestionBox.fromFullTree(dispatcher));
      assertDoesNotThrow(() -> ParseBox.fromFullTree(dispatcher));
   }

   @Test
   void pre264CommandPartsFailAtRegistration(){
      // Why registering the commands above is a real check: Fabric API refuses Brigadier argument types and plain
      // requirement lambdas as soon as they are added, so a missed one makes registerCommands throw
      assertThrows(UnsupportedOperationException.class, () -> argument("count", IntegerArgumentType.integer()));
      assertThrows(UnsupportedOperationException.class, () -> literal("legacy").requires(source -> true));
   }
}
