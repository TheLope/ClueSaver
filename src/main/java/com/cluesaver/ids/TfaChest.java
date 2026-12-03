/*
 * Copyright (c) 2026, TheLope <https://github.com/TheLope>
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 * 1. Redistributions of source code must retain the above copyright notice, this
 *    list of conditions and the following disclaimer.
 * 2. Redistributions in binary form must reproduce the above copyright notice,
 *    this list of conditions and the following disclaimer in the documentation
 *    and/or other materials provided with the distribution.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" AND
 * ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED
 * WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
 * DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE LIABLE FOR
 * ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES
 * (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES;
 * LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND
 * ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
 * (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS
 * SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */
package com.cluesaver.ids;

import java.util.Arrays;
import java.util.List;
import lombok.Getter;
import net.runelite.api.gameval.NpcID;
import net.runelite.api.gameval.ObjectID;

public class TfaChest
{
	// The vault chests are NPCs, not objects
	@Getter
	public static final List<Integer> npcIds = Arrays.asList(
		NpcID.TFA_REWARDS_CHEST_VAULT_CLOSED_MINE, // 16733 tfa vault chest mine closed - Open
		NpcID.TFA_REWARDS_CHEST_VAULT_OPEN_MINE);  // 16735 tfa vault rift mine open    - Search

	@Getter
	public static final List<Integer> objectIds = Arrays.asList(
		ObjectID.TFA_REWARDS_CHEST_LOBBY,         // 63299 tfa loot wheelbarrow lobby multiloc
		ObjectID.TFA_REWARDS_CHEST_LOBBY_OPEN);   // 63301 tfa loot wheelbarrow lobby full - Search
}
