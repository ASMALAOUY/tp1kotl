
fun main() {
    //Première opération
   println(12+766+90)
    //Calcul plus long
    println(12+32*78+89*65+78*78*76+99)

    //Parenthèses (contrôler l’ordre)

    println((2+6)*56+6*8+89+9*(8+5)*6)

   //Division en Double
    println(345.987/1.3444)

    //Déclarer des variables (scores des niveaux)

    //val
    val scoreL1 = 34
    val scoreL2 = 11
    val scoreL3 = 99


    // Total + moyenne (version simple en Int)

    val totalS = scoreL1 + scoreL2 + scoreL3
    val averageS = totalS / 3

    //AFFICHER
    println("le score est :")
    println(totalS)
    println(averageS)

    //Moyenne en Double + affichage formaté

    val averageSd = totalS / 3.0

    println("Total score = $totalS")
    println("Average score = %.2f".format(averageSd))

    //Calcul du boost
    val boostM = 3
    val scoreB = totalS * boostM
    val finalBoostedS = totalS + scoreB

    //Affichage boost + score final

    println("Score boost = $scoreB")
    println("Final boosted score = $finalBoostedS")
}