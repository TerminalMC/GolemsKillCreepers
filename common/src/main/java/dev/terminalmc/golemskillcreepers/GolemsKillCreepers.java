/*
 * Copyright 2026 TerminalMC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package dev.terminalmc.golemskillcreepers;

import dev.terminalmc.golemskillcreepers.util.Logging;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.gamerules.GameRule;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class GolemsKillCreepers {

    public static final String MOD_ID = "golemskillcreepers";
    public static final String MOD_NAME = "GolemsKillCreepers";
    public static final Logger LOG = Logging.getLogger(MOD_ID);

    public static GameRule<@NotNull Boolean> DO_IRON_GOLEMS_ATTACK_CREEPERS;
    public static GameRule<@NotNull Boolean> DO_IRON_GOLEMS_INSTAKILL_CREEPERS;

    public static void init() {
    }

    public static boolean doAttack(ServerLevel world) {
        return world.getGameRules().get(DO_IRON_GOLEMS_ATTACK_CREEPERS);
    }

    public static boolean doInstakill(ServerLevel world) {
        return world.getGameRules().get(DO_IRON_GOLEMS_INSTAKILL_CREEPERS);
    }
}
