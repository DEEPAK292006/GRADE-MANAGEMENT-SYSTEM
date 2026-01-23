Sample Grade Data for Testing

You can use these examples to manually test the input of your StudentGrade system or to verify the calculations in GradeCalculator.

1. High Achiever (GPA 4.0)

Student ID: S1001

Name: Alice Johnson

Courses & Scores:

Mathematics: 95

Physics: 92

Computer Science: 98

Literature: 90

Expected Average: 93.75

Expected GPA Point: 4.0

2. Average Performance

Student ID: S1002

Name: Bob Smith

Courses & Scores:

Mathematics: 75

History: 82

Chemistry: 68

Art: 88

Expected Average: 78.25

Expected GPA Points: Mixed (2.0, 3.0, 1.0, 3.0)

3. Weighted Average Scenarios

Use these values to test the calculateWeightedAverage method in GradeCalculator.java.

Course

Score

Weight (Credits)

Data Structures

85

4.0

Algorithms

90

4.0

Ethics

95

2.0

Physical Ed

70

1.0

Weighted Calculation Logic:
((85*4) + (90*4) + (95*2) + (70*1)) / (4+4+2+1)
= (340 + 360 + 190 + 70) / 11
= 960 / 11 ≈ 87.27

4. Edge Case: Failing Grades

Student ID: S1003

Name: Charlie Brown

Courses & Scores:

Calculus: 45

Biology: 55

Expected GPA Point: 0.0 (F)