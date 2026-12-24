package lostagent.sensitivityenhancer;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class SensitivityScreen extends Screen {
    private final Screen parent;

    public SensitivityScreen(Screen parent) {
        super(Component.literal("Sensitivity"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        this.addRenderableWidget(Button.builder(Component.literal("Bitti"), button -> {
            this.onClose();
        }).bounds((this.width - 200) / 2, this.height - 40, 200, 20).build());
    }

    @Override
    public void onClose() {
        this.minecraft.gui.setScreen(this.parent);
    }
}