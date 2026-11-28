package com.serilum.rainbegoneritual.util;

import com.serilum.rainbegoneritual.config.ConfigHandler;
import net.minecraft.network.protocol.game.ClientboundGameEventPacket;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.players.PlayerList;

public class Util {
	public static void clearWeather(ServerLevel serverLevel) {
		MinecraftServer server = serverLevel.getServer();
		int clearWeatherTime = ServerLevel.RAIN_DELAY.sample(serverLevel.getRandom());
		server.setWeatherParameters(clearWeatherTime, 0, false, false);

		if (!ConfigHandler.rainFadesOutAfterRitual) {
			stopRainAtOnce(serverLevel);
		}
	}

	public static void stopRainAtOnce(ServerLevel serverLevel) {
		serverLevel.setRainLevel(0.0F);
		serverLevel.setThunderLevel(0.0F);

		PlayerList playerList = serverLevel.getServer().getPlayerList();
		playerList.broadcastAll(new ClientboundGameEventPacket(ClientboundGameEventPacket.RAIN_LEVEL_CHANGE, 0.0F), serverLevel.dimension());
		playerList.broadcastAll(new ClientboundGameEventPacket(ClientboundGameEventPacket.THUNDER_LEVEL_CHANGE, 0.0F), serverLevel.dimension());
	}
}
