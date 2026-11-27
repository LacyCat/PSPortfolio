#include <iostream>
#include <vector>
#include <algorithm>
#include <cstring>
#include <random>
#include <chrono>

using namespace std;
using namespace std::chrono;

pair<int,int> mv[8] = {
    {1, 2}, {2, 1}, {2, -1}, {1, -2},
    {-1, -2}, {-2, -1}, {-2, 1}, {-1, 2}
};
int n;
bool visit[670][670];
vector<pair<int,int>> dots;
int count_avail(int x, int y) {
    int c = 0;
    for (pair<int,int> i : mv) {
        int m_x = x + i.first;
        int m_y = y + i.second;
        if ((m_x >= 1 && m_x <= n) && (m_y >= 1 && m_y <= n) && !visit[m_x][m_y]) {
            c++;
        }
    }
    return c;
}

bool attempt(int s_x, int s_y) {
    memset(visit, false, sizeof(visit));
    dots = {{s_x,s_y}};
    visit[s_x][s_y]=true;
    for (int i = 0; i < n*n - 1; i++) {
        pair<pair<int,int>,int> best = {{0, 0}, 9};
        for (pair<int,int> v : mv) {
            int m_x = s_x + v.first;
            int m_y = s_y + v.second;
            if ((m_x >= 1 && m_x <= n) && (m_y >= 1 && m_y <= n) && !visit[m_x][m_y]) {
                int c = count_avail(m_x,m_y);
                if (c <= best.second && (c != 0 || i == n*n - 2)) {
                    if (c < best.second) {
                        best = {{m_x,m_y},c};
                    }
                    else if (n % 2 == 1) {
                        int p_c = (n+1)/2;
                        int d_n = (p_c - m_x)*(p_c - m_x) + (p_c - m_y)*(p_c - m_y);
                        int d_b = (p_c - best.first.first)*(p_c - best.first.first) + (p_c - best.first.second)*(p_c - best.first.second);
                        if (d_b < d_n) best = {{m_x,m_y},c};
                    }
                    else {
                        int p_c = (n+1);
                        int d_n = (p_c - 2*m_x)*(p_c - 2*m_x) + (p_c - 2*m_y)*(p_c - 2*m_y);
                        int d_b = (p_c - 2*best.first.first)*(p_c - 2*best.first.first) + (p_c - 2*best.first.second)*(p_c - 2*best.first.second);
                        if (d_b < d_n) best = {{m_x,m_y},c};
                    }
                }
            }
        }
        if (best.second == 9) {
            return false;
        }
        s_x = best.first.first;
        s_y = best.first.second;
        dots.emplace_back(s_x, s_y);
        visit[s_x][s_y] = true;
    }
    return true;
}

int main() {
    auto start = chrono::steady_clock::now();
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    int x, y;
    cin >> n;
    cin >> x >> y;
    if (n % 2 == 1 && (x+y) % 2 == 1) {
        cout << "-1 -1";
        return 0;
    }

    dots.emplace_back(x,y);
    visit[x][y] = true;
    std::mt19937 gen(12345);
    while (true) {
        if (attempt(x,y)) {
            break;
        }
        if (steady_clock::now() - start > milliseconds(900)) {
            break;
        }
        std::shuffle(std::begin(mv), std::end(mv), gen);
    }

    if (dots.size() == 0) return 0;
    for (const auto& [first, second] : dots) {
        cout << first << " " << second << '\n';
    }
}


