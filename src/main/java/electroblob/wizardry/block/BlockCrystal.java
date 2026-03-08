package electroblob.wizardry.block;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;

public class BlockCrystal extends Block {

	public BlockCrystal(Material material) {
		super(material);
		setHarvestLevel("pickaxe", 2);
	}
}
