package abby.trinketlantern;

import com.mojang.logging.LogUtils;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;

@Mod(TrinketLantern.MOD_ID)
public class TrinketLantern {
	public static final String MOD_ID = "trinketlantern";
	public static final Logger LOGGER = LogUtils.getLogger();

	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MOD_ID);

	public static final DeferredItem<Item> CARRY_LANTERN = ITEMS.registerItem(
			"carry_lantern",
			Item::new,
			new Item.Properties().stacksTo(1)
	);
	public static final DeferredItem<Item> CARRY_SOUL_LANTERN = ITEMS.registerItem(
			"carry_soul_lantern",
			Item::new,
			new Item.Properties().stacksTo(1)
	);
	public static final DeferredItem<Item> CARRY_LANTERN_WATERPROOF = ITEMS.registerItem(
			"carry_lantern_waterproof",
			Item::new,
			new Item.Properties().stacksTo(1)
	);
	public static final DeferredItem<Item> CARRY_SOUL_LANTERN_WATERPROOF = ITEMS.registerItem(
			"carry_soul_lantern_waterproof",
			Item::new,
			new Item.Properties().stacksTo(1)
	);

	public TrinketLantern(IEventBus modEventBus) {
		ITEMS.register(modEventBus);
		modEventBus.addListener(this::addCreative);
	}

	private void addCreative(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey() != CreativeModeTabs.TOOLS_AND_UTILITIES) {
			return;
		}

		event.accept(CARRY_LANTERN);
		event.accept(CARRY_SOUL_LANTERN);
		event.accept(CARRY_LANTERN_WATERPROOF);
		event.accept(CARRY_SOUL_LANTERN_WATERPROOF);
	}
}
