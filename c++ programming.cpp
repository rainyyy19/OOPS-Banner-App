/*ATM Login Authentication System
Scenario:
If the entered PIN matches the stored PIN (1234), allow access; otherwise deny access after 3 attempts.
Question:
Write a C++ program using class to simulate ATM authentication.*/
#include <iostream>
#include <string>
using namespace std;

class Email {
    string t;

public:
    void getEmail() {
        getline(cin, t);
    }

    void check() {
        for (int i = 0; i < t.length(); i++) {
            t[i] = toupper(t[i]);
        }
        if (t.find("WIN") != -1 ||
            t.find("FREE") != -1 ||
            t.find("URGENT") != -1)
            cout << "Phishing Email";
        else
            cout << "Legitimate Email";
    }
};

int main() {
    Email e;
    cout << "Enter email:\n";
    e.getEmail();
    e.check();
    return 0;
}