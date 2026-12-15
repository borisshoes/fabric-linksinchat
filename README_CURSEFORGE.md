![Links in Chat](https://media.forgecdn.net/avatars/thumbnails/1408/459/256/256/638912728833894506.png)

# Links in Chat

**Share clickable links with the whole server or with one player. All Server-Sided; Players don't need any mods.**

[![Minecraft Version](https://cf.way2muchnoise.eu/versions/Minecraft_1331027_latest.svg?badge_style=for_the_badge)](https://www.curseforge.com/minecraft/mc-mods/links-in-chat/files) [![Server-side](https://img.shields.io/badge/Environment-Server--side-C65135?style=for-the-badge)](https://www.curseforge.com/minecraft/mc-mods/links-in-chat/files) [![Requires Fabric API](https://img.shields.io/badge/Requires-Fabric_API-DBD0B4?style=for-the-badge)](https://www.curseforge.com/minecraft/mc-mods/fabric-api)

[![Discord](https://img.shields.io/discord/1403978074550439966?style=for-the-badge&logo=discord&logoColor=white&label=Discord&color=5865F2)](https://discord.gg/dTKPeNEg6r) [![Source](https://img.shields.io/badge/Source-GitHub-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/borisshoes/fabric-linksinchat) [![Donate](https://img.shields.io/badge/Support-Donate-EA4AAA?style=for-the-badge)](https://borisshoes.net/donate)

## Features

- **Links everyone can click.** `/link` announces who is sharing and posts the link underlined in blue. One click opens it.
- **Private links.** `/linkwhisper` sends a link to one player, and the sender sees a copy of what they sent.
- **Only web links.** Links must use `http` or `https`. If you leave the scheme out, `https://` is added, so `example.com` works.
- **Team colors.** The sharer's name is shown in their team color.
- **Players stay in control.** A shared link is a normal Minecraft click event, so each player's own Chat Settings still apply, including the confirmation prompt before a link opens.
- **Built for servers.** No client mods, no config file and a permission node for each command.

## Getting Started

1. **Share a link.** `/link example.com/map` tells everyone online that you have a link to share and posts it as `https://example.com/map`.
2. **Send a link to one player.** `/linkwhisper <player> <link>` sends it only to that player.
3. **Open a link.** Click a shared link in chat. Depending on your Chat Settings, Minecraft asks you to confirm before opening it in your browser.

## Server Setup

Install Fabric Loader and [Fabric API](https://www.curseforge.com/minecraft/mc-mods/fabric-api) on your server, then put the Links in Chat jar in the `mods` folder. Players do not need to install anything, and there is nothing to configure.

## Need a Server?

[![RealisticNode Server Hosting](https://raw.githubusercontent.com/borisshoes/ArcanaNovum/main/non-mod-resources/realistic_node_837x80.png)](https://realisticnode.com/boris)

I've partnered with **[RealisticNode](https://realisticnode.com/boris)** for Minecraft server hosting. As someone with 15 years of Server Hosting experience, I can say they do everything right: You know exactly what hardware you are paying for, their dashboard is modern and their prices are fair. I put their Ryzen 9 9950X plan through hell with a group of friends and it held up. Use code **`BORIS`** at checkout for **10% off**.

*Disclaimer: I do earn a commission anytime someone uses my link and code, so if you are looking to host a server for you and your friends and you want to support my work, this is one way to do so.*

## Commands

* `/link <link>` Posts a clickable link in chat for every player online.
* `/linkwhisper <player> <link>` Sends a clickable link to one player.

Both commands have a Fabric API permission node with a vanilla permission level fallback, so servers can limit who shares links. The full reference is on GitHub: [commands](https://github.com/borisshoes/fabric-linksinchat#commands) and [permission nodes](https://github.com/borisshoes/fabric-linksinchat#permission-nodes).

## Try My Other Mods!

All server-side Fabric mods — no client installation required.

| | Mod | Description | Links |
|:---:|---|---|---|
| ![Arcana Novum](https://media.forgecdn.net/avatars/thumbnails/1408/440/64/64/638912711745820513.png) | **Arcana Novum** | Minecraft's biggest server-side magic mod: powerful items, multiblock structures, custom bosses and deep lore. | [![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)](https://github.com/borisshoes/ArcanaNovum) [![CurseForge](https://img.shields.io/badge/CurseForge-F16436?logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/arcana-novum) |
| ![Ancestral Archetypes](https://media.forgecdn.net/avatars/thumbnails/1408/450/64/64/638912717043980891.png) | **Ancestral Archetypes** | A highly configurable, Origins-style mod that lets players pick a mob to gain unique abilities! | [![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)](https://github.com/borisshoes/AncestralArchetypes) [![CurseForge](https://img.shields.io/badge/CurseForge-F16436?logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/ancestral-archetypes) |
| ![Ender Nexus](https://media.forgecdn.net/avatars/thumbnails/1408/451/64/64/638912720263764058.png) | **Ender Nexus** | Highly configurable /home, /spawn, /warp, /tpa and /rtp commands all in one, and individually disablable. | [![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)](https://github.com/borisshoes/EnderNexus/) [![CurseForge](https://img.shields.io/badge/CurseForge-F16436?logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/ender-nexus-fabric-teleports) |
| ![Fabric Mail](https://media.forgecdn.net/avatars/thumbnails/1408/452/64/64/638912722073531988.png) | **Fabric Mail** | An in-game virtual mailbox system for sending packages and messages between online and offline players. | [![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)](https://github.com/borisshoes/fabric-mail/) [![CurseForge](https://img.shields.io/badge/CurseForge-F16436?logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/fabric-mail) |
| ![Fabric Trade](https://media.forgecdn.net/avatars/thumbnails/1408/454/64/64/638912725376402999.png) | **Fabric Trade** | Adds /trade, a secure player-to-player trading interface. | [![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)](https://github.com/borisshoes/fabric-trade/) [![CurseForge](https://img.shields.io/badge/CurseForge-F16436?logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/fabric-trade) |
| ![Limited AFK](https://media.forgecdn.net/avatars/thumbnails/1408/458/64/64/638912727134752343.png) | **Limited AFK** | AFK detection and management with configurable kick thresholds for servers. | [![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)](https://github.com/borisshoes/LimitedAFK/) [![CurseForge](https://img.shields.io/badge/CurseForge-F16436?logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/limited-afk) |
| ![PulseNet](https://media.forgecdn.net/avatars/thumbnails/1869/980/64/64/639172576844358822.png) | **PulseNet** | A networking optimization mod that uses packet batching and other optimizations. Fully compatible with Krypton. | [![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white)](https://github.com/Pulse-MC/PulseNet) [![CurseForge](https://img.shields.io/badge/CurseForge-F16436?logo=curseforge&logoColor=white)](https://www.curseforge.com/minecraft/mc-mods/pulsenet) |

## Support

Questions go to the [Discord](https://discord.gg/dTKPeNEg6r), and bug reports and suggestions go to [GitHub Issues](https://github.com/borisshoes/fabric-linksinchat/issues).

## Support My Work

Links in Chat and all of my other mods are free and will stay that way. I make them in my spare time, so if they have been useful to you or your server and you would like to help keep development going, you can chip in at [borisshoes.net/donate](https://borisshoes.net/donate). Supporters get access to special skins in [Arcana Novum](https://www.curseforge.com/minecraft/mc-mods/arcana-novum), along with a special role and channel on the [Discord](https://discord.gg/dTKPeNEg6r). Every bit is always appreciated.

### License Notice

By using this project in any form, you hereby give your "express assent" for the terms of the license of this project, and acknowledge that I, BorisShoes, have fulfilled my obligation under the license to "make a reasonable effort under the circumstances to obtain the express assent of recipients to the terms of this License."
