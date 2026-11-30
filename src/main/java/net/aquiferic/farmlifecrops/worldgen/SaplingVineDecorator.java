package net.aquiferic.farmlifecrops.worldgen;

import com.mojang.serialization.MapCodec;
import java.util.ArrayList;
import net.minecraft.util.Util;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;

final class SaplingVineDecorator extends TreeDecorator {
    static final MapCodec<SaplingVineDecorator> CODEC = WildVineCrop.CODEC.fieldOf("crop")
            .xmap(SaplingVineDecorator::new, decorator -> decorator.crop);

    private final WildVineCrop crop;

    SaplingVineDecorator(WildVineCrop crop) {
        this.crop = crop;
    }

    @Override
    protected TreeDecoratorType<?> type() {
        return VineWorldgen.SAPLING_VINES.get();
    }

    @Override
    public void place(Context context) {
        double chance = crop.chances().sapling().get();
        if (chance == 0.0 || context.random().nextDouble() >= chance) {
            return;
        }

        var supports = new ArrayList<>(crop.hangsFromLeaves() ? context.leaves() : context.logs());
        Util.shuffle(supports, context.random());
        for (var support : supports) {
            var placement = crop.findPlacement(context.level(), support, context.random(), pos -> true, false);
            if (placement != null) {
                context.setBlock(placement.pos(), placement.state());
                return;
            }
        }
    }
}
