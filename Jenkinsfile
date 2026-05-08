pipeline {
    agent any
    tools {
        maven 'Maven3'
        nodejs 'Node18'
    }
    stages {
        // 1. 拉你的Github最新代码
        stage('拉取代码') {
            steps {
                checkout scm
            }
        }

        // 2. 打包前端Vue项目
        stage('打包前端') {
            steps {
                dir('frontend') {
                    sh 'npm config set registry https://registry.npmmirror.com'
                    sh 'npm install'
                    sh 'npm run build'
                }
            }
        }

        // 3. 把前端静态文件复制到后端的静态目录，路径大小写全对了！
        stage('同步前后端文件') {
            steps {
                sh 'cp -r frontend/dist/* RuoYi-Vue/src/main/resources/static/'
            }
        }

        // 4. 打包后端SpringBoot项目，进入大写的后端文件夹
        stage('打包后端') {
            steps {
                dir('RuoYi-Vue') {
                    sh 'mvn clean package -DskipTests'
                }
            }
        }

        // 5. 构建Docker镜像
        stage('构建镜像') {
            steps {
                sh 'docker build -t shanline-egg:latest .'
            }
        }

        // 6. 部署启动服务
        stage('部署服务') {
            steps {
                sh '''
                docker stop shanline-egg || true
                docker rm shanline-egg || true
                docker run -d -p 8888:8080 --name shanline-egg shanline-egg:latest
                '''
            }
        }
    }
}