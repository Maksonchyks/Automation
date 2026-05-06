package org.mushyn.soft_develo_by_testing;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mushyn.soft_develo_by_testing.companyModule.Company;
import org.mushyn.soft_develo_by_testing.companyModule.CompanyServiceImpl;
import org.mushyn.soft_develo_by_testing.companyModule.ICompanyService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/*
    @author Andrii
    @project Soft_develo_by_Testing
    @class CompanyServiceImplTest
    @version 1.0.0
    @since 13.03.2026 - 10.26
*/

class CompanyServiceImplTest {

    private final Company main = new Company(null,2);
    private final Company book = new Company(main,3);
    private final Company manager = new Company(main,4);
    private final Company developer = new Company(manager,8);
    private final Company design = new Company(manager,6);
    private final Company lawer = new Company(null,1);

    // додаткові рівні в структурі
    private final Company juniorDev = new Company(developer,9);
    private final Company internDev = new Company(juniorDev,10);
    private final Company trainee = new Company(internDev,11);

    private final List<Company> list = List.of(main, book, manager,developer, design);

    private final ICompanyService companyService = new CompanyServiceImpl();

    @BeforeEach
    void setUp() {
    }

    @AfterEach
    void tearDown() {
    }

    // Коли компанія дорівнює null — метод повинен повернути null
    @Test
    void whenCompanyIsNullThenNull() {
        Company result = companyService.getTopLevelParent(null);
        assertNull(result);
    }

    // Коли компанія не має батьківської компанії — вона є верхнім рівнем
    @Test
    void whenCompanyHasNoParentItIsOnTop() {
        Company result = companyService.getTopLevelParent(main);
        assertEquals(main, result);
    }

    // Коли компанія існує самостійно — вона є верхнім рівнем
    @Test
    void whenCompanyIsSingleItIsOnTop() {
        Company result = companyService.getTopLevelParent(lawer);
        assertEquals(lawer, result);
    }

    // Коли до верхньої компанії один крок — потрібно знайти верхню компанію
    @Test
    void whenCompanyHasOneStepToTheTopThenFindTop() {
        Company result = companyService.getTopLevelParent(book);
        assertEquals(main, result);
    }

    // Коли компанія має одного батька (manager), який веде до верхнього рівня
    @Test
    void whenCompanyHasOneStepThroughManagerThenFindTop() {
        Company result = companyService.getTopLevelParent(manager);
        assertEquals(main, result);
    }

    // Коли до верхньої компанії два кроки — потрібно знайти верхню компанію
    @Test
    void whenCompanyHasTwoStepsToTheTopThenFindTop() {
        Company result = companyService.getTopLevelParent(developer);
        assertEquals(main, result);
    }

    // Коли шлях до верхньої компанії проходить через manager у два кроки
    @Test
    void whenCompanyHasTwoStepsThroughManagerThenFindTop() {
        Company result = companyService.getTopLevelParent(design);
        assertEquals(main, result);
    }

    // Коли до верхньої компанії три кроки — потрібно знайти кореневу компанію
    @Test
    void whenCompanyHasThreeStepsToTheTopThenFindTop() {
        Company result = companyService.getTopLevelParent(juniorDev);
        assertEquals(main, result);
    }

    // Коли до верхньої компанії чотири кроки — потрібно знайти корінь
    @Test
    void whenCompanyHasFourStepsToTheTopThenFindTop() {
        Company result = companyService.getTopLevelParent(internDev);
        assertEquals(main, result);
    }

    // Коли до верхньої компанії п'ять кроків — потрібно знайти корінь
    @Test
    void whenCompanyHasFiveStepsToTheTopThenFindTop() {
        Company result = companyService.getTopLevelParent(trainee);
        assertEquals(main, result);
    }

    // Коли компанія незалежна (не має батьків) — повертається вона сама
    @Test
    void whenCompanyIsIndependentThenReturnItself() {
        Company result = companyService.getTopLevelParent(lawer);
        assertSame(lawer, result);
    }

    // Коли компанія вже є верхньою — метод повертає той самий об'єкт
    @Test
    void whenCompanyAlreadyTopThenReturnSameObject() {
        Company result = companyService.getTopLevelParent(main);
        assertSame(main, result);
    }

    // Коли метод викликається кілька разів — результат має бути однаковим
    @Test
    void whenCallingMethodMultipleTimesThenResultIsSame() {
        Company result1 = companyService.getTopLevelParent(developer);
        Company result2 = companyService.getTopLevelParent(developer);
        assertEquals(result1, result2);
    }

    // Коли ієрархія глибока через developer — повертається коренева компанія
    @Test
    void whenDeepHierarchyThroughDeveloperThenReturnRoot() {
        Company result = companyService.getTopLevelParent(trainee);
        assertEquals(main, result);
    }

    // Коли гілка йде через manager — коренем все одно є main
    @Test
    void whenBranchThroughManagerThenRootIsMain() {
        Company result = companyService.getTopLevelParent(design);
        assertEquals(main, result);
    }

}