# Sensitivity Enhancer

This mod basically adds a new and better way of setting your sensitivity in Minecraft. You give your mouse DPI and cm/360 and the mod sets the sensitivity for you! This is particularly good if you want to stay in the same sensitivity from your fps games (Though one cm/360 is not best for all games). 

## How to use
1. The menu is at Options > Controls > Mouse Settings > Enhanced Sensitivity.
2. Type in your DPI and preferred cm/360. You can find your DPI at your mouse software or on the manufacturer's page. If you don't know/couldn't find your DPI then it is probably 800, as it is the most common value for it.

**Note:** When this mod is installed, the original sensitivity slider doesn't do anything.

## Test Methodology
With 1600 DPI 43.2 cm/360, mouse movement simulated by a script, angle read from F3 screen which shows only 1 decimal place.
| Mouse movement | Expected | Measured |
|---|---|---|
| 10.8 cm | 90° | 90.0° |
| 21.6 cm | 180° | 180.0° |
| 43.2 cm | 360° | 360.0° |
| 43.2 cm with a spyglass | 45° | 45.0° |

## Requirements
- Minecraft 26.4.1
- Fabric Loader and Fabric API

## AI disclosure
This is my first mod, and I made it because I couldn't find a similar mod for "26.4.1". I used Claude to explain how things work. I also got some of the code from Claude. It also checked my code and helped me test the mod.

## License
MIT