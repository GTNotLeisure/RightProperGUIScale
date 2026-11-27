package com.github.basdxz.rightproperguiscale.command;

import java.util.Optional;

import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.NumberInvalidException;
import net.minecraft.command.WrongUsageException;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;
import net.minecraftforge.client.ClientCommandHandler;

import com.github.basdxz.rightproperguiscale.GUIScale;

public class GUIScaleCommand extends CommandBase {

    protected GUIScaleCommand() {}

    protected static final GUIScaleCommand INSTANCE = new GUIScaleCommand();
    protected static final String GUI_SCALE_COMMAND_NAME = "guiscale";
    protected static final String GUI_SCALE_COMMAND_USE_UNLOCALIZED = "commands.guiscale.usage";
    protected static final String GUI_SCALE_COMMAND_SUCCESS_UNLOCALIZED = "commands.guiscale.success";
    protected static final String GUI_SCALE_COMMAND_NUMBER_INVALID = "commands.guiscale.number_invalid";
    protected static final int GUI_SCALE_ARGUMENT_INDEX = 0;
    protected static final int GUI_SCALE_COMMAND_ARGUMENT_COUNT = 1;

    public static void register() {
        ClientCommandHandler.instance.registerCommand(GUIScaleCommand.INSTANCE);
    }

    public String getCommandName() {
        return GUI_SCALE_COMMAND_NAME;
    }

    public String getCommandUsage(ICommandSender sender) {
        return GUI_SCALE_COMMAND_USE_UNLOCALIZED;
    }

    public boolean canCommandSenderUseCommand(ICommandSender sender) {
        return true;
    }

    public void processCommand(ICommandSender sender, String[] args) {
        if (argsNull(sender, args) || argsWrongCount(args)) throw newWrongUsageException();
        var guiScale = parseGUIScale(args);
        if (!guiScale.isPresent()) throw newNumberInvalidGUIScaleValueException(args);
        updateGUIScale(guiScale.get());
        sendSuccessMessage(sender);
    }

    protected boolean argsNull(ICommandSender sender, String[] args) {
        return sender == null || args == null;
    }

    protected boolean argsWrongCount(String[] args) {
        return args.length != GUI_SCALE_COMMAND_ARGUMENT_COUNT;
    }

    protected CommandException newWrongUsageException() {
        return new WrongUsageException(GUI_SCALE_COMMAND_USE_UNLOCALIZED);
    }

    protected Optional<Float> parseGUIScale(String[] args) {
        try {
            float scale = Float.parseFloat(args[GUI_SCALE_ARGUMENT_INDEX]);
            return Float.isFinite(scale) ? Optional.of(scale) : Optional.empty();
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    protected CommandException newNumberInvalidGUIScaleValueException(String[] args) {
        return new NumberInvalidException(GUI_SCALE_COMMAND_NUMBER_INVALID, args[GUI_SCALE_ARGUMENT_INDEX]);
    }

    protected void updateGUIScale(float guiScale) {
        GUIScale.set(guiScale);
        GUIScale.save();
    }

    protected void sendSuccessMessage(ICommandSender sender) {
        sender.addChatMessage(newSuccessMessage());
    }

    protected IChatComponent newSuccessMessage() {
        return new ChatComponentTranslation(GUI_SCALE_COMMAND_SUCCESS_UNLOCALIZED, GUIScale.value());
    }
}
