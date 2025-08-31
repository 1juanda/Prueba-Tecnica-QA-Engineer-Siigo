package com.siigo.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class ThirdPartyProfile {
    public static final Target PROFILE = Target.the("mensaje de perfil creado")
            .locatedBy("//h2[contains(text(), 'Perfil del tercero')]");
}
