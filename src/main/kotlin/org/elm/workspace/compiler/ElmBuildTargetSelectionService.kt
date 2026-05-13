package org.elm.workspace.compiler

import com.intellij.openapi.components.Service
import com.intellij.openapi.components.service
import com.intellij.openapi.project.Project
import org.elm.workspace.ElmProject

@Service(Service.Level.PROJECT)
class ElmBuildTargetSelectionService {

    data class Selection(val elmProject: ElmProject, val target: ResolvedBuildTarget)

    @Volatile
    var selection: Selection? = null
}

val Project.elmBuildTargetSelection: ElmBuildTargetSelectionService
    get() = service()
