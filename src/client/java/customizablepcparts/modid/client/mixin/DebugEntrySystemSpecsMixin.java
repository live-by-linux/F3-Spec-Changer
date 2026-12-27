
package customizablepcparts.modid.client.mixin;

import customizablepcparts.modid.client.CustomSpecs;
import net.minecraft.client.gui.components.debug.DebugEntrySystemSpecs;
import net.minecraft.client.gui.components.debug.DebugScreenDisplayer;
import net.minecraft.client.gui.components.debug.DebugGroup;
import net.minecraft.client.gui.components.debug.DebugFact;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.Collection;
import java.util.List;
import java.util.function.Consumer;

@Mixin(DebugEntrySystemSpecs.class)
public class DebugEntrySystemSpecsMixin {

    @Redirect(
            method = "display",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/components/debug/DebugScreenDisplayer;addFactToGroup(Lnet/minecraft/client/gui/components/debug/DebugGroup;Ljava/lang/String;Ljava/util/function/Consumer;)V"
            )
    )
    private void customizeSystemFacts(
            DebugScreenDisplayer displayer,
            DebugGroup group,
            String label,
            Consumer<DebugFact> original
    ) {
        Consumer<DebugFact> replacement = original;

        switch (label) {
            case "CPU" -> {
                if (CustomSpecs.CPU != null)
                    replacement = fact -> fact.value(CustomSpecs.CPU);
            }
            case "Display" -> {
                if (CustomSpecs.DISPLAY != null)
                    replacement = fact -> fact.value(CustomSpecs.DISPLAY);
            }
        }

        displayer.addFactToGroup(group, label, replacement);
    }

    @Redirect(
            method = "display",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/components/debug/DebugScreenDisplayer;addToGroup(Lnet/minecraft/client/gui/components/debug/DebugGroup;Ljava/util/Collection;)V"
            )
    )
    private void customizeGpuLines(
            DebugScreenDisplayer displayer,
            DebugGroup group,
            Collection<String> originalLines
    ) {
        if (CustomSpecs.GPU == null && CustomSpecs.DRIVER == null) {
            displayer.addToGroup(group, originalLines);
            return;
        }

        List<String> lines = List.of(
                CustomSpecs.GPU != null ? CustomSpecs.GPU : originalLines.stream().findFirst().orElse(""),
                CustomSpecs.DRIVER != null ? CustomSpecs.DRIVER : originalLines.stream().skip(1).findFirst().orElse("")
        );

        displayer.addToGroup(group, lines);
    }
}




//26.4 gripe sheet

//WHY DOES 26.4 HAVE TO CHANGE THE F3 MENU
//  D;
//i just realized i have to update the gradle wrapper
//and everything else
//AUGH
//ive had to change this file over and over again
//hopefully nobody reads this

//I JUST REALIZED
//I NEED EVEN MORE BUGFIXING
//it boots now
//but it doesnt work
//!@#$%^&*()
//the f3 looks completely different
//AUUGH

//
