package org.commit.syndicate.commitsyndicate

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform