package net.guitarjoe.ghostmod.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.guitarjoe.ghostmod.util.ClientWeather;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.network.chat.Component;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.*;

public class GhostWeatherCommand {
    public static void register(CommandDispatcher<FabricClientCommandSource> dispatcher) {
        dispatcher.register(literal("ghostweather")
                .then(literal("clear").executes(ctx -> executeWeatherClear(ctx.getSource())))
                .then(literal("rain").executes(ctx -> executeWeatherRain(ctx.getSource())))
        );
    }

    private static int executeWeatherClear(FabricClientCommandSource source) {
        ClientWeather.setRain(0);
        ClientWeather.setThunder(0);
        Component feedback = Component.literal("Weather has been cleared!");
        source.sendFeedback(feedback);
        return Command.SINGLE_SUCCESS;
    }

    private static int executeWeatherRain(FabricClientCommandSource source) {
        ClientWeather.setRain(1);
        ClientWeather.setThunder(0);
        Component feedback = Component.literal("Weather changed to raining");
        source.sendFeedback(feedback);
        return Command.SINGLE_SUCCESS;
    }
}
