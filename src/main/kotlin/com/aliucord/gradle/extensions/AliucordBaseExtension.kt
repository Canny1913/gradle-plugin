/*
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with this program. If not, see <https://www.gnu.org/licenses/>.
 */

package com.aliucord.gradle.extensions

import org.gradle.api.Project
import org.gradle.api.plugins.ExtensionContainer
import org.gradle.api.provider.Property
import org.gradle.kotlin.dsl.property
import javax.inject.Inject

/**
 * Gets the registered base Aliucord extension from this project.
 * ```kt
 * project.extensions.getAliucordBase()
 * ```
 */
public fun ExtensionContainer.getAliucordBase(): AliucordBaseExtension =
    getByName("aliucord") as AliucordBaseExtension

/**
 * The interface through which Aliucord-related projects are configured through.
 */
public abstract class AliucordBaseExtension @Inject constructor(project: Project) {
    /**
     * Forces runtime to wait for debugger to be attached on project deploy.
     *
     * This property is optional and false by default.
     */
    public val waitForDebugger: Property<Boolean> = project.objects.property<Boolean>().convention(false)

    /**
     * Overrides the default package name used to automatically start the app upon deploy.
     *
     * This property is optional and set to 'com.aliucord' by default.
     */
    public val deployPackage: Property<String> = project.objects.property<String>().convention("com.aliucord")

}

