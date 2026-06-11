package net.alexthedolphin0.hexsable.actions.sublevel

import at.petrak.hexcasting.api.casting.castables.ConstMediaAction
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.getCachedEntity
import at.petrak.hexcasting.api.casting.getEntity
import at.petrak.hexcasting.api.casting.getVec3
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.iota.NullIota
import at.petrak.hexcasting.api.casting.mishaps.MishapBadEntity
import dev.ryanhcode.sable.Sable
import dev.ryanhcode.sable.api.entity.EntitySubLevelUtil
import dev.ryanhcode.sable.neoforge.gametest.SableTestHelper
import net.alexthedolphin0.hexsable.iota.SubLevelIota

class OpVec3SubLevel : ConstMediaAction {
    override val argc = 1
    override fun execute(
        args: List<Iota>,
        env: CastingEnvironment
    ): List<Iota> {
        val v = args.getVec3(0, argc)
        return listOf(
            SubLevelIota(
                Sable.HELPER.getContaining(env.world, v)?.uniqueId ?: return listOf(NullIota.INSTANCE)
            )
        )
        //env.assertEntityInRange
    }
}