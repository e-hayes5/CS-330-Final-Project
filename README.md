# CS-330-Final-Project
Pseudocode. Write pseudocode for an algorithm that produces a list of n random, unique integers, using the format and conventions used in your text. The range of possible values is 4n wide — so a list of 25 integers draws from 1 to 100 inclusive. You may assume a random-number function such as the linear congruential generator in java.util.Random, but you must remove the duplicates yourself. A Set would do this for you in Java; writing it yourself is the point, because the cost of that choice is part of your analysis. Describe your algorithm in prose as well as in pseudocode.

Working Java code. Implement the generator as a class that can produce any n with a constructor or variable change. Use a plain array rather than ArrayList. Show your code and its output for 25 randomly distributed unique integers.

Analysis. Determine the asymptotic efficiency class of your generator. You may assume Java's random-number call is Θ(1) for a single value and O(n) for n values. Account for the cost of your duplicate removal — that is where the interesting behavior comes from. Show the reasoning that gets you to your efficiency class, not just the answer. Use the formal mathematics in your discussion

Milestone 2 — First Sorting Algorithm and Measurement Harness
Milestone 1 gave you data. This milestone makes it measurable. See Final Project — Overview and Milestone 1 for the full project description.

Add a sorting algorithm. Choose one of the brute-force sorts from Module 3 — selection, insertion or bubble sort. Write it yourself; do not call a library sort.

Build your measurement harness. Instrument the sort so it counts basic operations, then run it repeatedly over lists from your generator. Capture the mean number of basic operations along with best-case and worst-case performance. Run it across list sizes that differ enough to show the growth — a few hundred, a thousand, several thousand. You may structure the framework that collects, averages and reports these figures however you like.

Report what you measured. State whether you collected CPU time or wall-clock time, and say why that choice matters. Show the calculations behind both your theoretical and your empirical complexity figures — not just the resulting numbers.
Final Project: Final Submission
In the final submission you add a second sorting algorithm to your Milestone 2 program, write the final report, and record a video. The project description is in the Overview and Milestone 1 assignment in Module 2.

In the final report you answer the project question. Does the measured running time of each sort grow at the rate of its efficiency class? If the measured running time does not grow at that rate, which factors cause the difference?

The task, the place for the work, the required writing and the materials for each problem are in the attached assignment document, CS330 Final Project Final Submission.pdf.

Problems

Second Sorting Algorithm (20 points)
Theoretical Efficiency (20 points)
Empirical Results and Comparison (30 points)
Code (10 points)
Video (20 points)
What to Turn In

Upload the following items to the Final Project Final Submission dropbox in Moodle.

The report as one PDF file. The report has the headings Problem 1, Problem 2, Problem 3, Problem 4 and Problem 5, in that order, and contains the writing listed under Write for each problem.
The link to your GitHub repository, CS330_Final_Project_XXX, under the heading Problem 4 of the report. The visibility of the repository is Public. The repository has every .java file of the program in one folder, which includes the generator, both sorts and the harness. The files are source files, not .class files. Paste the same link in the Submission comments of the dropbox.
The video as an .mp4 file of less than 200 MB, or a link to the video under the heading Problem 5 of the report. Before you submit a link, open the link in a private browser window to check that the video plays without a sign-in.
