/*
 * SPDX-License-Identifier: Apache-2.0
 *
 * Copyright 2020-2026 The JReleaser authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.jreleaser.gradle.plugin.internal

import org.gradle.api.Project
import org.gradle.api.plugins.JavaApplication

/**
 * Captures relevant information from a Gradle Project
 * to be used in JReleaser plugin configuration and tasks.
 *
 * @author Markus Hoffrogge
 * @since 1.24.0
 */
class JReleaserGradleProjectCapture {
    private final String name
    private final String group
    private final String version
    private final String description
    private final Map<String, ?> properties = [:]
    private final boolean isMultiProject;
    private final JavaApplication javaApplication

    static JReleaserGradleProjectCapture of(Project gradleProject) {
        return new JReleaserGradleProjectCapture(gradleProject)
    }

    private JReleaserGradleProjectCapture(Project gradleProject) {
        this.name = gradleProject.name
        this.group = gradleProject.group?.toString()
        this.version = gradleProject.version?.toString()
        this.description = gradleProject.description
        this.properties = gradleProject.properties.clone()
        this.isMultiProject = !gradleProject.rootProject.childProjects.isEmpty()
        this.javaApplication = (JavaApplication) gradleProject.extensions.findByType(JavaApplication)
    }

    String getName() {
        return name
    }

    String getGroup() {
        return group
    }

    String getVersion() {
        return version
    }

    String getDescription() {
        return description
    }

    Map<String, ?> getProperties() {
        return properties.clone()
    }

    Object findProperty(String propertyName) {
        return hasProperty(propertyName) ? property(propertyName) : null;
    }

    boolean hasProperty(String propertyName) {
        return properties.containsKey(propertyName)
    }

    Object property(String propertyName) {
        return properties[propertyName]
    }

    boolean isMultiProject() {
        return isMultiProject
    }

    JavaApplication getJavaApplication() {
        return javaApplication
    }
}
