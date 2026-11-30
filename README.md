# Project Name: TCG-storage Pokemon Database
<h4>One Line Summary</h4>
A Java Swing app that lets you add, delete, sort, save, and reload Pokémon cards in a simple, easy-to-run and use database backed by a plain-text file.
<h4>The Problem:</h4>
Trading card games are very popular, especially games like Pokémon or MTG, and have always been interesting to me. Unfortunately, when you have hundreds or thousands of cards it can be exceedingly difficult to keep track of the ones you have. It can also be a little scary taking the cards out if for some reason you need to look through them, especially when you have rarer cards that you would rather keep sealed away as to prevent damage. This can be quite an inconvenience for those who it matters to. As a result, I aim to make a small, easy-to-run app, which can store their cards on their computer instead of having to deal with the hassle of physical
cards.

<h4>How it works: </h4>
The app has "Card" objects which represent each card. There are card lists to handle display and storage. The app uses two copies of the card list. "container" acts as the main storage unit that holds the real data, while "model"
is a list of strings that acts as the on-screen content for the JList displays. Upon startup, the data file 'data.txt' is read by a BufferedReader, which populates "containter" and "model" with the contents of the file. Add checks the input (name, type, damage required, set and variant optional) and adds it to both "container" and "model". Del removes the selected index from both. Save writes each card's toData() into data.txt using a PrintWriter, replacing the old contents. Load, similar to startup, reads data.txt from a file and populates the "model" and "container" using BufferedReader. Sort (the dropdown menu) is the schedule feature which allows the content displayed by model to be sorted by either Name or Damage, or not sorted at all. <br>
<h5>Main Files</h5>
Main.java - UI, button logic, sort and display helpers <br>
data.txt - actual stored data from user<br>
Card.java - card data, and toString/toData<br>
Components.java - the swing components<br>
<img src="Screenshot 2026-11-29 190934.png" alt="A descriptive summary of the image" width="250">
<br>
<h4>Tech Stack</h4>
Language: Java <br>
Libraries: I/O, awt, SwingUI, awt.color, util <br>
External Applications: IntelliJ IDEA (for coding and running) <br>
Data Storage: plaintext file 'data.txt' <br>


<h4>How to Download and Run</h4>
This project is built and run in IntelliJ IDEA, and should be run as such. Please run it from IntelliJ using the steps below.<br>
Prerequisites: IntelliJ IDEA (community version is okay), and a JDK version 26.0.1 or newer (prior versions are untested and may not work) <br>
1. Open IntelliJ IDEA. <br>
   - If you are on the welcome screen, click "Get from VCS" <br>
   - If you are already in a project, at the top click File > New > Project from Version Control <br>
2. In the URL box paste the repo URL, which can be copied from the home page of this repo under 'Code' <br>
3. Choose the folder you would like to copy the repo into <br>
4. In the Project panel on the left, open src, then open Main.java <br>
5. Click the run button at the top of the screen (should be a green play button) <br>

<h4>Not working?: Possible Issues </h4>
   - Set the Java version <br>
      -> File > Project Structure > Project <br>
      -> set SDK to Java version 26.0.1 or newer, if none listed click SDK dropdown, choose Add SDK > Download JDK (26.0.1           or newer) and click download <br>
      -> Set language level to match the SDK <br>
      -> Click OK <br><br>
   - Make sure the src folder is marked as sources. If it shows any errors or doesn't have a Java icon then right-click and 
     mark directory as sources root <br><br>
   - Check working directory <br>
      -> Go to Run > Edit Configurations <br>
      -> Select the run config for the main file <br>
      -> Working dir should be the project root <br>
        ->> Points elsewhere, then change it and click OK <br>
<h4>Example Output:</h4>
<img src="Screenshot 2026-11-29 184501.png" alt="Example Output" width="400">
(typed values: Name: Pikachu, Type: Electric, Damage: 40, Variant: Unlimited, Set: Base Set)
For the schedule feature use the Sort by dropdown to sort by Name or Damage, Add and Del are disabled while sorted and choose None to re-enable them.


<h4>Roadmap:</h4>
<li>
 <label><input type="checkbox">Make basic output that allows you to add the cards to a list</label>
</li>
<li>
 <label><input type="checkbox">Implement saving, such that content is saved when 'save' is clicked</label>
</li>
<li>
 <label><input type="checkbox">Implement loading, such that content is loaded when 'load' is clicked</label>
</li>
<li>
 <label><input type="checkbox">Implement loading on app startup</label>
</li>
<li>
 <label><input type="checkbox">Implement sorting (schedule feature)</label>
</li>
<li>
 <label><input type="checkbox">Implement design features, specifically color/UI upgrades</label>
</li>
<li>
 <label><input type="checkbox">(Future) More detailed card view</label>
</li>
<li>
 <label><input type="checkbox">(Future) More sorting methods</label>
</li>

<h4>Demo:</h4>
<a href = "https://youtu.be/GNxpEDGELO0?si=kwxs50XP0bSGIxF-">Link</a>







































<br>
<br>
<br>
<br>
<br>
<br>
<br>
<br>
<br>
<br>
<br>
<hr>
final project for CS193
Project Goal: Trading card games are very popular, especially games like Pokémon or MTG, and have always been interesting to me. Unfortunately, when you have hundreds or thousands of cards it can be exceedingly difficult to keep track of the ones you have. It can also be a little scary taking the cards out if for some reason you need to look through them, especially when you have rarer cards that you would rather keep sealed away as to prevent damage. This can be quite an inconvenience for those who it matters to.

MVP Scope: My MVP will at have at minimum the following: User text entry for each card and Saving/Loading







Schedule - (For V2.0+)
 UI/visuals
 sorting/display for ease of use
color schemes
etc

Tech Stack: I'm going to use Java to write my program/app. Both the front-end and back-end will be in Java. I'll use the common Java libraries, such as Java.util (for storage, etc), Java.io (for saving, serializing objects), Java.Swing (for UI), and Java.awt (for events, etc). I will most likely use a csv or a plain text file to store data in. For data sources, I believe I won't need to add this unless I add newer features later on since this is mainly going to be used as a self-contained app.

Chunked Build Plan:

1. Set up the basic repo and coding environment
2. Create a basic user-entry system in which they enter name, type, stats, notes
3. Make it so that each time the user presses a button or closes the app it saves
4. Load the cards each time the user opens the app, and include the ones that were saved from previous closes
5. Allow the user to edit/remove cards, and keep an image url as another instance variable in the object
6. Set up the UI and make the basic functional UI with an add button, and a view button
7. Make the UI visually appealing, adding color schemes, etc
