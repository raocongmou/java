## 初始Docker

![image-20251111093237656](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20251111093237656.png)

![image-20251111093345076](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20251111093345076.png)

![image-20251111093624190](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20251111093624190.png)

### docker架构

![image-20251111094455128](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20251111094455128.png)

![image-20251111094622315](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20251111094622315.png)

![image-20251111101557886](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20251111101557886.png)

### 远程链接服务器DNS网络配置

![image-20251111104043840](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20251111104043840.png)

### 原docker镜像下载源配置daemon.json

![image-20251111105025569](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20251111105025569.png)

![image-20251111161756856](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20251111161756856.png)

[root@iZbp19r8mlzr9r9kopoebgZ docker]# curl -v https://index.docker.io/v1/search?q=java&n=1
[1] 30309
[root@iZbp19r8mlzr9r9kopoebgZ docker]# * About to connect() to index.docker.io port 443 (#0)
*   Trying 199.96.62.17...
* 连接超时
*   Trying 2a03:2880:f12a:83:face:b00c:0:25de...
* Failed to connect to 2a03:2880:f12a:83:face:b00c:0:25de: 网络不可达
* Failed connect to index.docker.io:443; 网络不可达
* Closing connection 0
curl: (7) Failed to connect to 2a03:2880:f12a:83:face:b00c:0:25de: 网络不可达

![image-20251111172816806](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20251111172816806.png)

### 数据卷

![image-20251112090409445](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20251112090409445.png)

### dockers自定义镜像

![image-20251112162442291](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20251112162442291.png)![image-20251112163023472](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20251112163023472.png)

![image-20251112164946811](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20251112164946811.png)

### 网络

![image-20251112201608463](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20251112201608463.png)

#### 总结

```dockerfile
# 1.首先创建一个网络桥接点
docker network create itheima
# 2.再查看网络列表是否存在itheima
docker network ls
# 3.创建两个docker容器
# 3.1先创建一个mysql容器
docker run -d \ # 运行再后台挂起
--name mysql \ # 创建容器名称为 mysql
-p 3307:3306 \ # 创建容器端口映射关系-宿主机->容器主机
-e TZ=Asia/Shanghai \ # 设置时区为亚洲/上海
-e MYSQL_ROOT_PASSWORD=123 \ # 设置MySQL的用户名root和密码123
-v /root/mysql/data:/var/lib/mysql \ # 创建本地数据映射容器数据存储文件目录
-v /root/mysql/conf:/etc/mysql/conf.d \ # 创建本地配置文件映射容器配置文件目录
-v /root/mysql/init:/docker-entrypoint-initdb.d \ # 创建本地初始化数据函数执行映射容器初始化数据函数执行所在目录
-- network itheima \ # 桥接网络到itheima
mysql:8 # 镜像名称:版本号
# 3-2在创建一个myapp容器
docker run -d \
--name myapp \
-p 8090:8080 \
app:1.0
# 4.桥接myapp网络到itheima
docker network connect itheima myapp
# 5.完成前四步相当于现在这两个容器(myapp、mysql)有了自己的网络名称，可以进入到myapp容器中ping一下mysql的网络是否联通
docker exec -it myapp bash
ping mysql

```

## Docker-compose使用

![image-20251113193128318](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20251113193128318.png)

### DockerCompose命令

![image-20251113193705899](C:\Users\86153\AppData\Roaming\Typora\typora-user-images\image-20251113193705899.png)
