package jonsnow.rhymio.di

import jonsnow.rhymio.ui.common.SnackBarHandler
import jonsnow.rhymio.ui.common.UiViewModel
import jonsnow.rhymio.utils.ContextUtils.getSettings
import kotlinx.coroutines.flow.MutableStateFlow
import org.koin.android.ext.koin.androidApplication
import org.koin.androidx.workmanager.dsl.workerOf
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module


object Di {

  private val baseModule = module {
    single { androidApplication().getSettings() }
    singleOf(::App)
  }

  private val extensionModule = module {
    includes(baseModule)
  }



  private val uiModules = module {
    singleOf(::SnackBarHandler)
    viewModelOf(::UiViewModel)
  }

  val appModule = module {
    includes(baseModule)
    includes(extensionModule)
    includes(uiModules)
  }
}
