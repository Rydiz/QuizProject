fun main() {


    // Initializing variables of the userscore and correct answers
    var userScore = 0
    val correctAnswers = listOf("B","C","A","C","D")


    // A function that validates the users input and gives a reaction & updates the users score
    fun validateAnswer(input: String,answer: String) {
        if (input in correctAnswers) {
            println("Interesting answer...")
            if(input == answer) {
                userScore++
            }
        } else if (input !in correctAnswers) {
            println("That wasn't even an option!")
        }}


    // Welcome message and name prompt
    println("Welcome to the 10 question challenge!")

    println("What is your name?")

    val userName = readln().lowercase().capitalize()

    println("Welcome $userName!\n\nIt's time for the first question....")



    // First Question
    println("Who created the LLM known as Grok?\n A. Openai\n B. xAi\n C. Meta\n D. Google")

    val firstAnswer = readln().capitalize()
    validateAnswer(firstAnswer,correctAnswers[0])


    // Second Question
    println("Who wrote the fantasy novel 'The Hobbit'? \n A. JK Rowling\n B. Stephen King\n C. J.R.R Tolkien\n D. George R.R Martin")

    val secondAnswer = readln().capitalize()
    validateAnswer(secondAnswer,correctAnswers[1])


    // Third Question
    println("Who was the first man on the moon? \n A. Neil Armstrong\n B. Elon Musk\n C. Marco Polo\n D. Winston Churchill")

    val thirdAnswer = readln().capitalize()
    validateAnswer(thirdAnswer,correctAnswers[2])

    // Fourth Question
    println("Who won the 2025 tennis Australian Open? \n A. Novak Djokovic\n B. Carlos Alcaraz\n C. Janik Sinner\n D. Roger Federer")

    val fourthAnswer = readln().capitalize()
    validateAnswer(fourthAnswer,correctAnswers[3])


    // Fifth Question
    println("Which style of economics did Ludwig Von Mises teach? \n A. Classical\n B. Keynesian\n C. Chicago Style\n D. Austrian")

    val fifthAnswer = readln().capitalize()
    validateAnswer(fifthAnswer,correctAnswers[4])


    // Final score is given
    if(userScore == 5) {
    println("The quiz is now completed.\n You scored a perfect score of $userScore/5!!") }
    else { println("The quiz is now completed.\n You scored $userScore/5!")}

    }

