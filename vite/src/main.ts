import Antd from 'ant-design-vue';
import 'ant-design-vue/dist/reset.css';
import { createApp } from 'vue';
import App from './App.vue';
import router from './router';
import '@/assets/iconfont/iconfont.js';
import { createPinia } from 'pinia'



// main.ts
//引入全局样式
// import './styles/main.scss';
const pinia = createPinia()

const accessToken = (window as any).g_accessToken || ''

const init = () => {
  createApp(App).use(Antd).use(router).use(pinia).mount("#app");
};

if (process.env.NODE_ENV === 'development') {
  // 本地开发需要等待全局变量初始化
  setTimeout(() => {
    init();
  }, 2000);
} else {
  console.log('初始化app');
  init();
}
