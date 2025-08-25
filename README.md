# INF112 Project – *Unknown*

* Team: *Rosa Enhjørninger* (Gruppe 8): *Lilly Thi Bui, Emma Wergedahl, Marius Marthinsen, Othilie Rugaard Langholm, Tamara, Szekszardi*
* Trello: https://trello.com/b/CDzq0wg3/rosa-enhj%C3%B8rninger

## Om spillet
The Wizard, Gerald, was about to make a mixture from an ancient book in his collection.
He was about to gather the ingredients when he saw that the book was taken!
He needs to find the 'Book of tearum Foliarum saculum' before the night ends, or havoc might break lose!
Can you help Gerald find his book?

In the game, we will meet enemies and need to collect objects on the way. Bring the book back to Gerald in order to win!

## Kjøring
* Kompileres med `mvn compile` eller `mvn compile exec:java`. 
* Kjøres med `mvn exec:java`.
* Avsluttes med `esc` eller å lukke vindu.
* Testes med `mvn test`.
* Tester integrasjonstester med `mvn verify`.
* Lag Jar fil med `mvn package` og kjør Jar filene med `java -jar target/The-Book-of-tearum-Foliarum-saculum-1.0-SNAPSHOT-fat.jar`. Hvis nødvendig, kan du hoppe over tester med `mvn -Dmaven.test.skip=true package`.

* Krever Java 21 eller senere.

## Kjente feil

## Credits

__Sprite resources__
- Wizard sprite sheet: https://opengameart.org/content/wizards
    - Credit to bleutailfly
    - Credit to AntumDeluge for his rework https://opengameart.org/content/human-bases-cabbit-rework and to Cabbit https://opengameart.org/node/24944
    - File named: "wizard.png"
- Bat sprite sheet: https://opengameart.org/content/bat-sprite
    - Credit to Bagzie
    - File named "bat.png"
- Skeleton sprite sheet: https://opengameart.org/content/skeletons-rework
    - Credit to AntumDeluge (author)
    - Credit to  artisticdude, LordNeo, & Jordan Irwin (AntumDeluge) for creating the sprite sheet
    - File named "warrior_skeleton.png"
- Rat sprite sheet: https://opengameart.org/content/rodents-rat-rework 
    - Credit to AntumDeluge (author)
    - Credit to Tuomo Untinen (Reemax) & Jordan Irwin (AntumDeluge) for creating the sprite sheet
    - File named "rat.png"
- BossDragon sprite sheet: https://opengameart.org/content/flying-dragon-rework
    - Credit to AntumDeluge (author)
    - Credit to ZaPaper & Jordan Irwin (AntumDeluge) for creating the sprite sheet
    - Credit to http://www.buko-studios.com/ 
    - Commisioned by PlayCraft: https://www.playcraftapp.com/ 
    - File named "flying_dragon.png"
- HealthPotion sprite sheet: https://opengameart.org/content/potion-bottles
    - Credit to Rafaelchm (author)
    - File named "potion_green.png"
- Book sprite sheet: https://opengameart.org/content/rpg-book-icons-pack
    - Credit to CraftPix.net 2D Game Asset (author)
    - File named "33.png"
- DragonFireSpell & FireSpell sprite sheet: https://opengameart.org/content/alot-of-particles-torch-fire-special-effect-alotofparticle22 
    - Credit to JosesAlotofthings
    - File named "fire.png"
- Chest sprite sheet: https://opengameart.org/content/treasure-chests-32x32
    - Credit to Bonsaiheldin
    - File named: "treasure_chests_32x32.zip"
- Tutorial map sheet: https://opengameart.org/content/top-down-dungeon-tileset
    - Credit to Michele "Buch" Bucelli and Abram Connelly as the assets sponsor.
    - File named: "sheet.png"
- HP bar sprite sheet: https://opengameart.org/content/health-bars
    - Credit to intergalactic (author)
    - Files named "green_bar.png" & "red_bar.png"

__Sound resources__
- Lightningspell sound: https://opengameart.org/content/4-projectile-launches 
    - Credit to Michael Baradari 
    - File named "slimeball.wav"
- DragonFireSpell & FireSpell sound: https://opengameart.org/content/spell-4-fire
    - Credit to Bart K. (author)
    - File named "foom_0.mp3"
- Walking sound: https://opengameart.org/content/foot-walking-step-sounds-on-stone-water-snow-wood-and-dirt 
    - Credit to Jute
    - Files named: "stepdirtX.wav" with X between 1 to 5
- Hurt sound: https://opengameart.org/content/hurt-death-sound-effect-for-character
    - Credit to Badre_Eddine
    - Files named: "X.mp3" with X between 12 and 16
- Pick up wand sound: https://opengameart.org/content/level-up-power-up-coin-get-13-sounds
    - Credit to wobbleboxx 
    - Files named: "SoundPack01.zip"

__Music resources__
- Menu music: https://opengameart.org/content/open-the-gate
    - Credit to Alexandr Zhelanov
    - Credit to https://soundcloud.com/alexandr-zhelanov
    - File named "menu.mp3"
- Settings music: https://opengameart.org/content/menu-music
    - Credit to mrpoly (author)
    - File named "awesomeness.wav"
- Level music: https://opengameart.org/content/cave-01
    - Credit to Fantasy Musica (author)
    - Credit to Beau Buckley
    - File named "cave1.ogg"
- Boss music: https://opengameart.org/content/colossal-boss-battle-theme
    - Credits to Matthew Pablo (author)
    - File named "Colossal Boss Battle Theme.zip"
- Victory music: https://opengameart.org/content/cant-stop-winning-rpg-orchestral-essentials-battle-victory-music
    - Credit to InspectorJ (author)
    - Credit to Jonathan Shaw for composing this sound track
    - File named "Can't Stop Winning MP3.zip"
- Defeat music: https://opengameart.org/content/medieval-defeat-theme
    - Credit to RandomMind (author)
    - File named "defeat.mp3"
- Opening music (book gone): https://opengameart.org/content/watcher
    - Credit to Alexandr Zhelanov
    - File named "Watcher.mp3"
- Opening music (intro): https://opengameart.org/content/epic-departure
    - Credit to Of Far Different Nature
    - File named "Of Far Different Nature - Scene - Epic Departure (CC-BY).mp3"

__Box 2D resources__
- Credit to Connor Anderson "LibGDX - Box2D - Hello Box2D World!" (whole serie 1 - 10): https://www.youtube.com/watch?v=_y1RvNWoRFU

__State and GameStateManager__
- Credit to Brent Aureli Codes 
    - Part 2: Game States - Make Video Games w/ LibGDX: Flappy Bird : https://www.youtube.com/watch?v=gR88EZEXEQg
    - Part 3: Game State Manager - Make Video Games w/ LibGDX: Flappy Bird : https://www.youtube.com/watch?v=24p1Mvx6KFg


__Timer for BossDragon__
- Credit to AminePaelo "Setting time for a particular action to be happened-LidGdx" : https://gamedev.stackexchange.com/questions/135391/setting-time-for-a-particular-action-to-be-happened-libgdx 
