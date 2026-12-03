package com.example.badcode;

import java.text.SimpleDateFormat;
import java.util.*; // Checkstyle (AvoidStarImport)

/**
 * Classe volontairement buggee pour tester l'analyse statique.
 * <p>Balise HTML non fermee (Javadoc doclint)
 *
 * @author dev
 */
public class bad_Class_Name { // Checkstyle (TypeName)

    private static final SimpleDateFormat SDF = new SimpleDateFormat("yyyy-MM-dd"); // SpotBugs (STCAL_STATIC_SIMPLE_DATE_FORMAT_INSTANCE)
    public int Public_Mutable_Field = 999; // Checkstyle (VisibilityModifier, MemberName, MagicNumber)
    private String unusedField = "inutile"; // PMD (UnusedPrivateField) & SpotBugs (URF_UNREAD_FIELD)
    private Date creationDate;

    public bad_Class_Name(Date creationDate) {
        this.creationDate = creationDate; // SpotBugs (EI_EXPOSE_REP2)
    }

    /**
     * Calcule un resultat.
     *
     * @param mauvaisNomDeParametre ne correspond pas au parametre reel (Javadoc / Checkstyle)
     */
    // Manque @return dans la Javadoc et Javadoc manquante sur d'autres methodes
    public String processData(String input) {
        int UnusedLocal = 0; // PMD (UnusedLocalVariable) & Checkstyle (LocalVariableName)

        // Comparaison de String par reference
        if (input == "admin") { // SpotBugs (ES_COMPARING_STRINGS_WITH_EQ), PMD (CompareObjectsWithEquals), Error Prone (ReferenceEquality)
            input.trim(); // SpotBugs (RV_RETURN_VALUE_IGNORED) & Error Prone (ReturnValueIgnored)
        }

        // Conditions imbriquees inutiles + absence d'accolades
        if (input != null)
            if (input.length() > 42) // Checkstyle (NeedBraces, MagicNumber) & PMD (CollapsibleIfStatements)
                System.out.println(input); // PMD (SystemPrintln)

        // Comparaison de tableaux avec .equals()
        int[] a = {1, 2, 3};
        int[] b = {1, 2, 3};
        if (a.equals(b)) { // SpotBugs (EC_BAD_ARRAY_COMPARE) & Error Prone (ArrayEquals)
            return new String("egal"); // PMD (StringInstantiation) & SpotBugs (DM_STRING_CTOR)
        }

        // Dereferencement garanti de null + catch vide
        String alwaysNull = null;
        try {
            if (alwaysNull.isEmpty()) { // SpotBugs (NP_ALWAYS_NULL)
                return "vide";
            }
        } catch (Exception e) { // PMD (EmptyCatchBlock) & SpotBugs (DE_MIGHT_IGNORE)
        }

        return null; // PMD (ReturnEmptyCollectionRatherThanNull si collection, mais mauvais pattern ici)
    }

    public Date getCreationDate() {
        return creationDate; // SpotBugs (EI_EXPOSE_REP : expose un objet mutable interne)
    }

    // Manque @Override + equals() sans hashCode()
    public boolean equals(Object obj) { // Error Prone (MissingOverride, EqualsHashCode) & SpotBugs (HE_EQUALS_USE_HASHCODE)
        if (!(obj instanceof bad_Class_Name)) {
            return false;
        }
        bad_Class_Name other = (bad_Class_Name) obj;
        return this.Public_Mutable_Field == other.Public_Mutable_Field;
    }
}
