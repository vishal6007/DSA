class Solution {
public:
    vector<vector<int>>ans;
    void fun(vector<int>&A,int B,vector<int>&v,int i)
    {
      if(i==A.size())
      {
          return;
      }
      if(B==0)
      {
          ans.push_back(v);
      }
        while(i<A.size() && B-A[i]>=0)
        {
            if(B-A[i]>=0)
            {
                v.push_back(A[i]);
                fun(A,B-A[i],v,i);
                i++;
                v.pop_back();
            }
        }
    }
    vector<vector<int>> combinationSum(vector<int>& candidates, int target) {
        sort(candidates.begin(),candidates.end());
        vector<int>v;
        set<int>s(candidates.begin(),candidates.end());
        candidates.assign(s.begin(),s.end());
        
        fun(candidates,target,v,0);
        return ans;
    }
};
