# Bit Casino

Bit Casino is a pixel-art casino built with Java Swing for Gonzaga University's CPSC 224 course. Set up a session for up to four players, then choose blackjack, roulette, slots, or Plinko from the lobby. All four games use virtual credits and share the same player session.

## Games

| Game | How to play |
| --- | --- |
| [Blackjack](src/games/blackjack) | Try to get closer to 21 than the dealer without going over. |
| [Roulette](src/games/roulette) | Place chips on the betting layout and spin the wheel. |
| [Slots](src/games/slots) | Spin the reels and see which symbols line up. |
| [Plinko](src/games/plinko) | Drop a ball and watch it bounce through the peg board. |

## Run locally

Install JDK 17 or newer, then clone the repository:

```sh
git clone https://github.com/bradencalme-maker/bit-casino-java.git
cd bit-casino-java
```

### VS Code

Open the repository folder in VS Code with Java support installed. Open [CasinoFrame.java](src/menu/CasinoFrame.java) and select **Run** above its `main` method. The game opens at the splash screen.

### Windows PowerShell

From the repository root, run:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
$sources = Get-ChildItem src -Recurse -File -Filter '*.java' |
    Select-Object -ExpandProperty FullName
javac -cp "lib/*" -d out $sources
java -cp "out;src;lib/*" menu.CasinoFrame
```

### macOS or Linux

From the repository root, run:

```sh
mkdir -p out
find src -name '*.java' -print0 | xargs -0 javac -cp 'lib/*' -d out
java -cp 'out:src:lib/*' menu.CasinoFrame
```

The compile command includes the bundled JUnit library in `lib`. The runtime classpath includes `out` for compiled classes and `src` for game resources.

## Project structure

| Location | Purpose |
| --- | --- |
| [src/menu/CasinoFrame.java](src/menu/CasinoFrame.java) | Application entry point. Uses Swing's `CardLayout` to switch between player setup, the lobby, and the four games in one window. |
| [src/menu](src/menu) | Splash screen, player selection, lobby, and shared navigation components. |
| [src/games](src/games) | Game panels and logic, organized by game. |
| [src/player/GameSession.java](src/player/GameSession.java) | Session shared by the lobby and all four game panels. |
| [lib](lib) | Bundled libraries, including JUnit. |

## Team

Built by the Gonzaga University CPSC 224 project team. See the [commit history](https://github.com/bradencalme-maker/bit-casino-java/commits/main/) for individual contributions.
