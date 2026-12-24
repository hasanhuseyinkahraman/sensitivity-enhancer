package lostagent.sensitivityenhancer;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.StringWidget;

public class SensitivityScreen extends Screen {
    private final Screen parent;
    private EditBox cmBox;
    private EditBox cpiBox;
    private StringWidget message;
    public SensitivityScreen(Screen parent) {
        super(Component.literal("Sensitivity"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        this.cpiBox = new EditBox(this.font, (this.width - 200) / 2, 20, 200, 20, Component.literal("DPI"));
        this.cpiBox.setValue(String.valueOf( SensitivitySettings.cpi ));
        this.addRenderableWidget(this.cpiBox);
        
        
        this.cmBox = new EditBox(this.font, (this.width - 200) / 2, 60, 200, 20, Component.literal("cm/360"));
        this.cmBox.setValue(String.valueOf( SensitivitySettings.cmper360 ));
        this.addRenderableWidget(this.cmBox);
        
        this.message = new StringWidget((this.width - 200) / 2, 90, 220, 20, Component.literal(""), this.font);
        this.addRenderableWidget(this.message);

        this.addRenderableWidget(Button.builder(Component.literal("Bitti"), button -> {
            try {
            SensitivitySettings.cmper360 = Double.parseDouble(this.cmBox.getValue().replace(",", "."));
            SensitivitySettings.cpi = Integer.parseInt(this.cpiBox.getValue());
            IO.println("Settings saved.");
            this.onClose(); 
            }

            catch (NumberFormatException e) {
                IO.println("Error saving settings.");
                this.message.setMessage(Component.literal("Error saving settings, mayhaps not a number?"));
            }
            
        }).bounds((this.width - 200) / 2, this.height - 40, 200, 20).build());
    }

    @Override
    public void onClose() {
        this.minecraft.gui.setScreen(this.parent);
    }
}