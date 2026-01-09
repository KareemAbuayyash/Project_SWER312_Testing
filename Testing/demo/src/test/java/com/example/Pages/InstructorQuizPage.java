package com.example.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InstructorQuizPage extends BasePage {

    // XPath to navigate to Quizzes from sidebar
    private By quizzesMenuLink = By.xpath("//*[@id=\"root\"]/div/aside/nav/a[3]");
    
    // XPath for Quizzes title
    private By quizzesTitle = By.xpath("//*[@id=\"root\"]/div/div/div/div/div[1]/div/h2");
    
    // XPath to click course dropdown
    private By courseDropdown = By.xpath("//*[@id=\"rc-tabs-0-panel-create\"]/div/div/div/div/form/div[1]/div/div[2]/div/div/div/div/span");
    
    // XPath for Beginner French option
    private By beginnerFrenchOption = By.xpath("//div[@title='Beginner French']");
    
    // Quiz form fields
    private By quizTitleField = By.xpath("//*[@id=\"title\"]");
    private By questionsPerPageField = By.xpath("//*[@id=\"pageSize\"]");
    private By navigationModeDropdown = By.xpath("//*[@id=\"rc-tabs-0-panel-create\"]/div/div/div/div/form/div[3]/div[2]/div/div/div[2]/div/div/div/div/span/span[2]");
    private By linearNavigationOption = By.xpath("//div[@title='Linear Navigation']");
    private By addQuestionButton = By.xpath("//*[@id=\"rc-tabs-0-panel-create\"]/div/div/div/div/form/div[5]/div/div/div/div/button");
    
    // Question fields
    private By questionTextField = By.xpath("//*[@id=\"questions_0_text\"]");
    private By questionTypeDropdown = By.xpath("//*[@id=\"rc-tabs-0-panel-create\"]/div/div/div/div/form/div[5]/div[2]/div[2]/div[1]/div/div/div[2]/div/div/div/div/span/span[1]");
    private By singleChoiceOption = By.xpath("//div[@title='Single Choice']");
    private By questionPointsField = By.xpath("//*[@id=\"questions_0_weight\"]");
    
    // Options
    private By addOptionButton = By.xpath("//*[@id=\"rc-tabs-0-panel-create\"]/div/div/div/div/form/div[5]/div[2]/button");
    private By option1Field = By.xpath("//*[@id=\"questions_0_options_0\"]");
    private By option2Field = By.xpath("//*[@id=\"questions_0_options_1\"]");
    private By option3Field = By.xpath("//*[@id=\"questions_0_options_2\"]");
    private By option4Field = By.xpath("//*[@id=\"questions_0_options_3\"]");
    
    // Correct answer and submit
    private By correctAnswerDropdown = By.xpath("//*[@id=\"rc-tabs-0-panel-create\"]/div/div/div/div/form/div[5]/div[2]/div[6]/div/div/div/div/div/div/span/span[1]");
    private By createQuizButton = By.xpath("//*[@id=\"rc-tabs-0-panel-create\"]/div/div/div/div/form/div[7]/div/div/div/div/button");
    
    // Quiz Submissions
    private By quizSubmissionsMenuLink = By.xpath("//*[@id=\"root\"]/div/aside/nav/a[4]");
    private By selectCourseDropdown = By.xpath("//*[@id=\"root\"]/div/div/div/div/div/div[2]/div/div[1]/div/div/span");
    private By selectQuizDropdown = By.xpath("//*[@id=\"root\"]/div/div/div/div/div/div[2]/div/div[2]/div/div/span/span[1]");
    private By viewAnswerButton = By.xpath("//*[@id=\"root\"]/div/div/div/div/div[2]/div[2]/div/div/div/div/div/div/div/table/tbody/tr/td[4]/button");
    private By studentNameCell = By.xpath("//*[@id=\"root\"]/div/div/div/div/div[2]/div[2]/div/div/div/div/div/div/div/table/tbody/tr/td[1]");

    public InstructorQuizPage(WebDriver driver) {
        super(driver);
    }

    public InstructorQuizPage navigateToQuizzes() {
        click(quizzesMenuLink);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }

    public String getQuizzesTitle() {
        return text(quizzesTitle);
    }

    public InstructorQuizPage selectCourse() {
        click(courseDropdown);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }

    public InstructorQuizPage selectBeginnerFrench() {
        click(beginnerFrenchOption);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }

    public InstructorQuizPage fillQuizTitle(String title) {
        type(quizTitleField, title);
        return this;
    }

    public InstructorQuizPage fillQuestionsPerPage(String count) {
        type(questionsPerPageField, count);
        return this;
    }

    public InstructorQuizPage selectNavigationMode() {
        click(navigationModeDropdown);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        click(linearNavigationOption);
        return this;
    }

    public InstructorQuizPage clickAddQuestion() {
        scrollToElement(addQuestionButton);
        click(addQuestionButton);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }

    public InstructorQuizPage fillQuestionText(String question) {
        type(questionTextField, question);
        return this;
    }

    public InstructorQuizPage selectQuestionType() {
        scrollToElement(questionTypeDropdown);
        click(questionTypeDropdown);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        scrollToElement(singleChoiceOption);
        click(singleChoiceOption);
        return this;
    }

    public InstructorQuizPage fillQuestionPoints(String points) {
        type(questionPointsField, points);
        return this;
    }

    public InstructorQuizPage clickAddOption() {
        click(addOptionButton);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }

    public InstructorQuizPage fillOption1(String option) {
        type(option1Field, option);
        return this;
    }

    public InstructorQuizPage fillOption2(String option) {
        type(option2Field, option);
        return this;
    }

    public InstructorQuizPage fillOption3(String option) {
        type(option3Field, option);
        return this;
    }

    public InstructorQuizPage fillOption4(String option) {
        type(option4Field, option);
        return this;
    }

    public InstructorQuizPage selectCorrectAnswer(String answer) {
        click(correctAnswerDropdown);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        By answerOption = By.xpath("//div[@title='" + answer + "']");
        click(answerOption);
        return this;
    }

    public InstructorQuizPage clickCreateQuiz() {
        scrollToElement(createQuizButton);
        click(createQuizButton);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }
    
    public InstructorQuizPage navigateToQuizSubmissions() {
        click(quizSubmissionsMenuLink);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }
    
    public InstructorQuizPage selectCourseForSubmissions() {
        click(selectCourseDropdown);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        By beginnerFrenchOption = By.xpath("//div[@title='Beginner French']");
        click(beginnerFrenchOption);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }
    
    public InstructorQuizPage selectQuizForSubmissions() {
        click(selectQuizDropdown);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        By quiz1Option = By.xpath("//div[@title='QUIZ 1']");
        click(quiz1Option);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }
    
    public String getStudentName() {
        return text(studentNameCell);
    }
    
    public InstructorQuizPage clickViewAnswer() {
        click(viewAnswerButton);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return this;
    }

}
