
package com.qa.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class FirstTest {

    @Test
    public void verifierPremierTest() {

        // Afficher un message de confirmation
        System.out.println("Le framework de test fonctionne correctement !");

        // Vérifier que le résultat du calcul est correct
        Assert.assertEquals(2 + 2, 4,
                "Le résultat du calcul est incorrect");
    }
}
