package dev.yixboost.ytterbium;

import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

public class ModEffects {

    public static final RegistryEntry<StatusEffect> RADIATION = registerStatusEffect("radiation",
            new RadiationEffect(StatusEffectCategory.HARMFUL, 0xbb8844)
                    .addAttributeModifier(EntityAttributes.JUMP_STRENGTH,
                            Identifier.of(Ytterbium.MOD_ID, "radiation"),  0.1f,
                            EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));

    private static RegistryEntry<StatusEffect> registerStatusEffect(String name, StatusEffect statusEffect) {
        return Registry.registerReference(Registries.STATUS_EFFECT, Identifier.of(Ytterbium.MOD_ID, name), statusEffect);
    }

    public static void registerEffects() {

    }
}
