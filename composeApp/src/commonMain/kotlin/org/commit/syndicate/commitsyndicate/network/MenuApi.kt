package org.commit.syndicate.commitsyndicate.network

import org.commit.syndicate.commitsyndicate.model.MenuItem

interface MenuApi {
    suspend fun getMenuItems(): List<MenuItem>
} 