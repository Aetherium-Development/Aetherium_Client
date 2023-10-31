package club.aetherium.client.modules.hud;

import club.aetherium.api.module.Module;
import club.aetherium.api.module.meta.MetaCategory;
import club.aetherium.api.module.meta.ModuleMetadata;

/**
 * A test module. for testing.
 *
 * @author refactoring
 * @date 30-10-2023
 * @project Aetherium_Client
 */
@ModuleMetadata(name = "Test Module", description = "Test module, used for testing.")
public class TestModule extends Module {
    @Override
    public String getText() {
        return "Hello, world!";
    }

    public void test() {}
}