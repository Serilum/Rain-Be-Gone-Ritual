package com.serilum.rainbegoneritual.config;

import com.serilum.collective.config.DuskConfig;
import com.serilum.rainbegoneritual.util.Reference;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class ConfigHandler extends DuskConfig {
	public static HashMap<String, List<String>> configMetaData = new HashMap<>();

	@Entry public static boolean rainFadesOutAfterRitual = true;

	public static void initConfig() {
		configMetaData.put("rainFadesOutAfterRitual", Arrays.asList(
			"Whether the rain fades out after the ritual instead of stopping at once."
		));

		DuskConfig.init(Reference.NAME, Reference.MOD_ID, ConfigHandler.class);
	}
}
