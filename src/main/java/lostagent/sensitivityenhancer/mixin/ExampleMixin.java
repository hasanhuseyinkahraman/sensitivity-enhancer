package lostagent.sensitivityenhancer.mixin;
import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import lostagent.sensitivityenhancer.SensitivityCalculator;
import lostagent.sensitivityenhancer.SensitivitySettings;

@Mixin(MouseHandler.class)
public class ExampleMixin {
	@ModifyVariable(method = "turnPlayer", at = @At("STORE"), index = 9)
	private double useMySensitivity(double vanillaCubed) {
		return SensitivityCalculator.calculateCubed(SensitivitySettings.cpi, SensitivitySettings.cmper360);

	}
}