package net.alexthedolphin0.hexsable.actions.sublevel

import at.petrak.hexcasting.api.casting.castables.ConstMediaAction
import at.petrak.hexcasting.api.casting.eval.CastingEnvironment
import at.petrak.hexcasting.api.casting.getCachedEntity
import at.petrak.hexcasting.api.casting.getEntity
import at.petrak.hexcasting.api.casting.iota.Iota
import at.petrak.hexcasting.api.casting.iota.NullIota
import at.petrak.hexcasting.api.casting.mishaps.MishapBadEntity
import dev.ryanhcode.sable.Sable
import dev.ryanhcode.sable.api.entity.EntitySubLevelUtil
import dev.ryanhcode.sable.neoforge.gametest.SableTestHelper
import net.alexthedolphin0.hexsable.iota.SubLevelIota

class OpEntitySubLevel : ConstMediaAction {
    override val argc = 1
    override fun execute(
        args: List<Iota>,
        env: CastingEnvironment
    ): List<Iota> {
        val e = args.getEntity(env.world,0, argc)
        env.assertEntityInRange(e)
        if (Sable.HELPER.getTrackingOrVehicleSubLevel(e)!=null)
            return listOf(SubLevelIota(Sable.HELPER.getTrackingOrVehicleSubLevel(e)!!.uniqueId))
        if (Sable.HELPER.getContaining(e)!=null)
            return listOf(SubLevelIota(Sable.HELPER.getContaining(e)!!.uniqueId))
        return listOf(NullIota.INSTANCE)
    }
}