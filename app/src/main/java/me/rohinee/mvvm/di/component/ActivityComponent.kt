package me.rohinee.mvvm.di.component

import dagger.Component
import me.rohinee.mvvm.di.ActivityScope
import me.rohinee.mvvm.di.module.ActivityModule
import me.rohinee.mvvm.ui.topheadline.TopHeadlineActivity

@ActivityScope
@Component(dependencies = [ApplicationComponent::class], modules = [ActivityModule::class])
interface ActivityComponent {

    fun inject(activity: TopHeadlineActivity)


}