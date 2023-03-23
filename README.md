CSC1035 Project 2 (Team Project)
================================
<h3>Team 07 <br>(Joshua Brooks, Joe Derrett, Alexander Frew, Ishan Frew, Ishan Kalra, Alexander Lines)  </h3>
***
This is a program to: Create, Delete, Edit, and Play a quiz dependent on certain parameters that the user defined, this
section will go over a basic overview of the program and then into more detail about each part of the program, its
function, and how it works im conjunction with the rest of the parts.
***
How to use the program:
1) Run the program
2) Select an option from the menu presented to the user (1-8)
3) Dependent on the user's input, multiple options are presented, these are described as they are shown:
    1) If the user chooses the first option, they are to choose a pre-set or custom-created quiz from the database and
    will take the quiz as a player, this will run them through a set of questions, and they will have to choose the 
    correct answer (we know you understand quizzes, just for clarity) after they have completed the quiz, they are 
    given a score and returned to the main menu.
    2) If the user chooses the second option, they are given the necessary options to create a quiz, this includes:
    either choosing to create a randomly generated quiz with a random amount of questions and random topics included, 
    or to create a fully customisable quiz with a custom amount of questions and topics to the user's choosing, this 
    quiz is then stored within the database for either themselves or other users to play if they choose option i).
    3) Option 3 will allow the user to edit a previously created quiz taken from the database. This means they can add, 
    edit, and delete questions from the quiz to their liking.
    4) With option 4, the user can create a question that is stored in the database and can be used within the quizzes,
    they are given multiple options of what type of question to create, including short answer, multiple choice etc.
    5) Similar to option 3), option 5) will allow the user to edit a question, changing the actual question itself, 
    changing the answer or other options presented, this, in turn, will either increase or decrease the difficulty of 
    the question.
    6) Simply put, option 6) presents the user with all questions that have been created and are stored in the database,
    furthermore, if the user wishes, after choosing a topic, only the questions that fit in that topic will be 
    presented, this means if they wish to create a quiz with certain topic questions, they can see them easily.
    7) The function of outputting all questions to file, takes all the questions stored in the database, converts them
    into an array list and converts that into a .txt file.
    8) Exits the program
4) After the user has done their selected input (apart from 8)), they are returned to the main menu to choose another
option if they do wish
5) If not, they will choose option 8) and exit the program (Thanks for using our quiz project!)
***

