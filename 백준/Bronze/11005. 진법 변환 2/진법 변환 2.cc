#include <iostream>
#include <string>

int main()
{
    int N, B;
    std::cin >> N >> B;

    std::string result;

    while (N > 0)
    {   
        int remainderB = N % B;

        if (remainderB < 10)
        {
            result.insert(result.begin(), remainderB + '0');
        }
        else if (remainderB >= 10)
        {
            result.insert(result.begin(), remainderB - 10 + 'A');
        }
        N /= B;
    }

    std::cout << result;

    return 0;
}