package echoid.classcraft.client.Menu.custom;

import echoid.classcraft.ClassCraft;
import echoid.classcraft.data.classification.Race;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.ImageWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import java.util.Vector;

public class ClassSelectionScreen extends Screen {

    private int screenX;
    private int screenY ;
    private Button button;
    private int buttonWidth = 120;
    private int buttonHeight = 20;
    private Button next;
    private Button previous;
    private int movementButtonSize = 20;
    private ImageWidget background;
    private int backgroundWidth = 300;
    private int backgroundHeight = 250;
    private int backgroundCordX;
    private int backgroundCordY;
    private Vector<Race> Races = new Vector<>();
    private Race playerRace;
    private int index = 0;

    private int selectionIndex = 0;
    private String mainTitle = "Select Character Race";
    private String subTitle;

    public ClassSelectionScreen(Component title) {
        super(title);
    }

    @Override
    protected void init() {
        screenX = this.width;
        screenY = this.height;

        if (Races.isEmpty()) {
            registerRaces();
        }

        draw();
    }

    private void registerRaces(){
        Races.add(new Race("Aasimar", ""));
        Races.add(new Race("Dragonborn", ""));
        Races.add(new Race("Dwarf", ""));
        Races.add(new Race("Elf", ""));
        Races.add(new Race("Gnome", ""));
        Races.add(new Race("Goliath", ""));
        Races.add(new Race("Halfling", ""));
        Races.add(new Race("Human", ""));
        Races.add(new Race("Orc", ""));
        Races.add(new Race("Tiefling", ""));

        subTitle = Races.get(index).getName();
    }

    private void deleteGui(){
        this.removeWidget(button);
        this.removeWidget(background);
    }
    private void draw(){
        background = ImageWidget.sprite(backgroundWidth, backgroundHeight, Identifier.fromNamespaceAndPath(ClassCraft.MOD_ID, "class_selection_screen_background"));;
        backgroundCordX = (screenX - backgroundWidth) / 2;
        backgroundCordY = (screenY - backgroundHeight) / 2;
        background.setPosition(backgroundCordX, backgroundCordY);

        this.addRenderableWidget(background);

        button = Button.builder(Component.nullToEmpty("Select"), (btn) -> {
            switch (selectionIndex) {
                case 0:
                    playerRace = Races.get(index);
                    mainTitle = "Select Character Class";
                break;
            }
            selectionIndex++;
            index = -1;
            nextRace();
            // mere
        }).bounds((screenX - buttonWidth) / 2, screenY - buttonHeight - 20, buttonWidth, buttonHeight).build();

        next = Button.builder(Component.nullToEmpty(">"), (btn) -> {
            nextRace();
        }).bounds((backgroundCordX + backgroundWidth + movementButtonSize), backgroundCordY + backgroundHeight/2, movementButtonSize, movementButtonSize).build();

        previous = Button.builder(Component.nullToEmpty("<"), (btn) -> {
            previousRace();
        }).bounds((backgroundCordX - 20 - movementButtonSize), backgroundCordY + backgroundHeight/2, movementButtonSize, movementButtonSize).build();

        this.addRenderableWidget(button);
        this.addRenderableWidget(next);
        this.addRenderableWidget(previous);
    }

    void nextRace(){
        switch (selectionIndex) {
            case 0: subTitle = Races.get((++index) % Races.toArray().length).getName();
                break;
        }
    }
    void previousRace(){
        switch (selectionIndex) {
            case 0: subTitle = Races.get((--index) % Races.toArray().length).getName();
                break;
        }
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float delta) {
        super.extractRenderState(graphics, mouseX, mouseY, delta);
        graphics.text(this.font, mainTitle, (screenX - this.font.width(mainTitle))/2, 40 - this.font.lineHeight - 10, 0xFFFFFFFF, true);
        graphics.text(this.font, subTitle, (backgroundCordX + 10), backgroundCordY + this.font.lineHeight, 0xFF000000, false);

    }

    @Override
    public void tick() {
        if(this.minecraft.gui.screen().width != screenX || this.minecraft.gui.screen().height != screenY) {
            screenX = this.minecraft.gui.screen().width;
            screenY = this.minecraft.gui.screen().height;
            deleteGui();
            draw();
        }
    }
}