# JWT：
登录后发的令牌

## 三部分
 header（类型+算法）
 
payload（用户信息）
  
signature（验签防篡改）；
   
只验签名认人，用户信息不存服务端。
## 和 Session 的区别：

Session 存服务端、靠 sessionId 查

JWT 信息在令牌里、服务端只验不存。