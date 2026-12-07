Bit Casino
Bit Casino is a pixel-art casino built with Java Swing for Gonzaga University's CPSC 224 course. Set up a session for up to four players, then head to the lobby to play blackjack, roulette, slots, or Plinko with virtual credits. All four games share the same player session.
Games
Game	At the table
Blackjack	Play a hand against the dealer and try to get closer to 21 without going over.
Roulette	Place chips on the betting layout and spin the wheel.
Slots	Spin the reels and see which symbols line up.
Plinko	Drop a ball and watch it bounce through the peg board.


Run locally
Use JDK 17 or newer. Clone the repository and open its root folder:
git clone https://github.com/bradencalme-maker/bit-casino-java.git
cd bit-casino-java
In VS Code: With Java support installed, open [CasinoFrame.java](src/menu/CasinoFrame.java) and select Run above its main method. This starts the full casino at the splash screen.

From a terminal: Use the commands for your platform. Keep the repository root as your working directory so the games can find their artwork.
Windows PowerShell
New-Item -ItemType Directory -Force out | Out-Null
$sources = Get-ChildItem src -Recurse -File -Filter '*.java' |
    Select-Object -ExpandProperty FullName
javac -cp "lib/*" -d out $sources
java -cp "out;src;lib/*" menu.CasinoFrame
macOS or Linux
mkdir -p out
find src -name '*.java' -print0 | xargs -0 javac -cp 'lib/*' -d out
java -cp 'out:src:lib/*' menu.CasinoFrame
The compile command includes the bundled JUnit library. The runtime classpath includes both the compiled classes in out and the resources in src.
How the project fits together
- [CasinoFrame](src/menu/CasinoFrame.java) is the entry point. It uses a Swing CardLayout to switch between the splash screen, player setup, lobby, and game panels in one window.
- [GameSession](src/player/GameSession.java) holds the session passed to the lobby and all four game panels.
- Game implementations are organized by game. Menu components handle player selection, the lobby, and shared navigation.
Team
Built by the Gonzaga CPSC 224 project team. See the contribution history for individual contributions.
