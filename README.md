# Wearable Lanterns

A vanilla friendly mod that makes lanterns more useful while adventuring or caving.

This branch ports the mod to NeoForge 1.21.1. It keeps the original item behavior and replaces the Fabric Trinkets integration with Curios API.

## Supported Versions

- Minecraft: 1.21.1
- NeoForge: 21.1.228
- Curios API: 9.5.1+1.21.1
- LambDynamicLights: 4.8.8+1.21.1

## Dependencies

Curios API is required because the wearable lantern slot is a Curios slot.

LambDynamicLights is required on the client because dynamic light is the core purpose of the mod. Without it, the items still register, show recipes, craft, and equip in the Curios slot, but they do not emit dynamic light or render cosmetically.

## Tested

Tested in a Create+ modpack with Curios API 9.5.1+1.21.1 and LambDynamicLights 4.8.8+1.21.1:

- Items appear in-game.
- Recipes appear in EMI.
- Items can be crafted.
- The Curios lantern slot uses the correct texture.
- Lanterns emit dynamic light while held and while equipped in the Curios slot.

Also tested without LambDynamicLights:

- Items appear in-game.
- Recipes appear in EMI.
- Items can be crafted.
- Items equip in the Curios slot.
- Lanterns do not emit dynamic light.
