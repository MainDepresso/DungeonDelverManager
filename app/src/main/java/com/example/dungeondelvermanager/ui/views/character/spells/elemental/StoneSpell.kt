package com.example.dungeondelvermanager.ui.views.character.spells.elemental

import androidx.compose.runtime.Composable
import com.example.dungeondelvermanager.R
import com.example.dungeondelvermanager.utils.Spell
import com.example.dungeondelvermanager.utils.SpellCard
import com.example.dungeondelvermanager.utils.SpellUse
import com.example.dungeondelvermanager.utils.SpellUseOption
import com.example.dungeondelvermanager.utils.interfaces.Identifier
import com.example.dungeondelvermanager.utils.renderString

class StoneSpell : Identifier {

    override val id: String
        get() = renderString(R.string.stone_spell_name)

    @Composable
    override fun Ui() {
        SpellCard(spell)
    }

    val spell = Spell(
        name = id,
        uses = listOf(
            SpellUse(
                tier = 1,
                options = listOf(
                    SpellUseOption(
                        ap = 1,
                        mp = 0,
                        desc = renderString(R.string.stone_spell_1_1)
                    )
                ),
                upcast = null
            ),
            SpellUse(
                tier = 1,
                options = listOf(
                    SpellUseOption(
                        ap = 1,
                        mp = 0,
                        desc = renderString(R.string.stone_spell_2_1)
                    ),
                    SpellUseOption(
                        ap = 2,
                        mp = 0,
                        desc = renderString(R.string.stone_spell_2_2)
                    ),
                    SpellUseOption(
                        ap = 3,
                        mp = 0,
                        desc = renderString(R.string.stone_spell_2_3)
                    )
                ),
                upcast = renderString(R.string.stone_spell_2_u)
            ),
            SpellUse(
                tier = 1,
                options = listOf(
                    SpellUseOption(
                        ap = 1,
                        mp = 1,
                        desc = renderString(R.string.stone_spell_3_1)
                    ),
                    SpellUseOption(
                        ap = 2,
                        mp = 1,
                        desc = renderString(R.string.stone_spell_3_2)
                    ),
                    SpellUseOption(
                        ap = 3,
                        mp = 1,
                        desc = renderString(R.string.stone_spell_3_3)
                    )
                ),
                upcast = renderString(R.string.stone_spell_3_u)
            )
        )
    )
}