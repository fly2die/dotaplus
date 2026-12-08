package com.f2d.dota;

import net.fabricmc.api.Environment;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.ClientModInitializer;

import com.f2d.dota.init.DotaModParticles;
import com.f2d.dota.init.DotaModArmorModels;

@Environment(EnvType.CLIENT)
public class DotaModClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// Start of user code block mod constructor
		// End of user code block mod constructor
		DotaModArmorModels.clientLoad();
		DotaModParticles.clientLoad();
		// Start of user code block mod init
		// End of user code block mod init
	}
	// Start of user code block mod methods
	// End of user code block mod methods
}