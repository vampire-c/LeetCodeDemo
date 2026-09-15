package leetcode.problems;

/*
你正在参加一场比赛，给你两个 正 整数 initialEnergy 和 initialExperience 分别表示你的初始精力和初始经验。
另给你两个下标从 0 开始的整数数组 energy 和 experience，长度均为 n 。
你将会 依次 对上 n 个对手。第 i 个对手的精力和经验分别用 energy[i] 和 experience[i] 表示。当你对上对手时，需要在经验和精力上都 严格 超过对手才能击败他们，然后在可能的情况下继续对上下一个对手。
击败第 i 个对手会使你的经验 增加 experience[i]，但会将你的精力 减少  energy[i] 。
在开始比赛前，你可以训练几个小时。每训练一个小时，你可以选择将增加经验增加 1 或者 将精力增加 1 。
返回击败全部 n 个对手需要训练的 最少 小时数目。
 */
class Solution2383 {
    public static void main(String[] args) {
        int initialEnergy = 5;
        int initialExperience = 3;
        int[] energy = new int[]{1, 4, 3, 2};
        int[] experience = new int[]{2, 6, 3, 1};
        new Solution2383().minNumberOfHours(initialEnergy, initialExperience, energy, experience);
    }


    public int minNumberOfHours(int initialEnergy, int initialExperience, int[] energy, int[] experience) {
        int ans = 0;
        int l = energy.length;
        for (int i = 0; i < l; i++) {
            int e = energy[i];
            if (initialEnergy <= e) {
                ans += e + 1 - initialEnergy;
                initialEnergy = e + 1;
            }
            initialEnergy -= e;

            int ex = experience[i];
            if (initialExperience <= ex) {
                ans += ex + 1 - initialExperience;
                initialExperience = ex + 1;
            }
            initialExperience += ex;
        }
        return ans;
    }
}
