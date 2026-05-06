
package com.mycompany.studentlist;

public class StudentList {

    public static void main(String[] args) {

        String[] names = {
            "MST AYSHA SIDDIKA",
            "SIMA AKTHER MUNNI",
            "ABDULLAH AL MAMUN",
            "SALMAN AHMED",
            "MST TAHMINA",
            "BISHAL SAHA",
            "S.H EMAM TALUKDAR",
            "ASRAFUL HASAN",
            "SORON ALI",
            "TANVIR ISLAM",
            "MD MOKTARUZZAMAN",
            "MD JAHIDUL ISLAM",
            "MST KOLSUMA BEGUM",
            "MST RIHA BRGUM",
            "JOYSREE DAS",
            "JAHID HASAN",
            "MD ABDUL AZIZ TUFAYEL",
            "TASNIM JAHAN",
            "TAHSIN ZAMAN",
            "HADI AHMED HISHAM",
            "MST AMINA AKTHER",
            "ESHIKA PAUL SUPTA",
            "SABBIR HOSSEN",
            "SABRINA TASMIN TOUHIDA",
            "JUKLKAR NAYEM SAMI",
            "MD RUMMAN BILLAL",
            "NILKANTO DEV",
            "MD ABDULLAH AL JUBAIR SAGOR",
            "SAYDA TASNIM AKHI",
            "PRONOY CHOWDHURY TALUKDAR",
            "MD RAKIB AHMED SANIM",
            "JUBAYER AHMED",
            "SRI BAPPI MOHON DEV",
            "SHARMI PAUL",
            "SHASHWOTI RANI DATTA",
            "TAJ ISLAM DIPU",
            "SAKIR HOUSEN SAKIR",
            "BAYEZID HUSSAIN BADOL",
            "MD BELAL HOSSAIN",
            "MASUD AHMED",
            "KANRAN AHMED",
            "ENAMUL HASAN",
            "SABBIR HUSSEN",
            "SAHIDUL RAHMAN MAHID",
            "MINHA AKTER SHILPA"
        };

        // Student Rolls
        int[] rolls ={
            871246, 871248, 871249, 871251, 871252, 871253, 871254, 871255, 871259, 871260, 871262, 871265, 871266, 871271, 871273, 871274, 871275, 871276, 871277,871278, 871279, 871280, 871281, 871282, 871283, 871284,
            871288, 871291, 871294, 871296, 871297, 873257, 887355, 887356, 887357, 887359, 887362, 888767, 888768, 888769, 888770, 888772, 888774, 888775, 888776, 888777, 888779// 👉 same order maintain করে বাকিগুলো add করো
        };

        String department = "Computer Science";

        System.out.println("=== Student List ===\n");

        int size = Math.min(names.length, rolls.length);

        for (int i = 0; i < size; i++) {
            System.out.println("Roll: " + rolls[i] +  " Name: " + names[i] + " Dept: " + department);
        }
    }
}