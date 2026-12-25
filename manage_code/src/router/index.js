	import {
		createRouter,
		createWebHashHistory
	} from 'vue-router'
	import news from '@/views/news/list'
	import discusschongwuxinxi from '@/views/discusschongwuxinxi/list'
	import chongwuxinxi from '@/views/chongwuxinxi/list'
	import jiyangyuyue from '@/views/jiyangyuyue/list'
	import yuyuechuli from '@/views/yuyuechuli/list'
	import address from '@/views/address/list'
	import discusschongwushangcheng from '@/views/discusschongwushangcheng/list'
	import chongwushangpin from '@/views/chongwushangpin/list'
	import storeup from '@/views/storeup/list'
	import users from '@/views/users/list'
	import chongwushangcheng from '@/views/chongwushangcheng/list'
	import forum from '@/views/forum/list'
	import discussyuyuechuli from '@/views/discussyuyuechuli/list'
	import chongwuleixing from '@/views/chongwuleixing/list'
	import fankuiyujianyi from '@/views/fankuiyujianyi/list'
	import chat from '@/views/chat/list'
	import yonghu from '@/views/yonghu/list'
	import systemNotice from '@/views/systemNotice/list'
	import orders from '@/views/orders/list'
	import discusschongwushangpin from '@/views/discusschongwushangpin/list'
	import config from '@/views/config/list'
	import shangpinleixing from '@/views/shangpinleixing/list'
	import jiyangjilu from '@/views/jiyangjilu/list'
	import usersCenter from '@/views/users/center'

export const routes = [{
		path: '/login',
		name: 'login',
		component: () => import('../views/login.vue')
	},{
		path: '/',
		name: '首页',
		component: () => import('../views/index'),
		children: [{
			path: '/',
			name: '首页',
			component: () => import('../views/HomeView.vue'),
			meta: {
				affix: true
			}
		}, {
			path: '/updatepassword',
			name: '修改密码',
			component: () => import('../views/updatepassword.vue')
		}
		
		,{
			path: '/usersCenter',
			name: '管理员个人中心',
			component: usersCenter
		}
		,{
			path: '/news',
			name: '新闻资讯',
			component: news
		}
		,{
			path: '/discusschongwuxinxi',
			name: '宠物信息评论-评论',
			component: discusschongwuxinxi
		}
		,{
			path: '/chongwuxinxi',
			name: '宠物信息',
			component: chongwuxinxi
		}
		,{
			path: '/jiyangyuyue',
			name: '宠物寄养预约服务',
			component: jiyangyuyue
		}
		,{
			path: '/yuyuechuli',
			name: '预约处理',
			component: yuyuechuli
		}
		,{
			path: '/address',
			name: '地址',
			component: address
		}
		,{
			path: '/discusschongwushangcheng',
			name: '宠物商城评论-评论',
			component: discusschongwushangcheng
		}
		,{
			path: '/chongwushangpin',
			name: '宠物商品',
			component: chongwushangpin
		}
		,{
			path: '/storeup',
			name: '我的收藏',
			component: storeup
		}
		,{
			path: '/users',
			name: '管理员',
			component: users
		}
		,{
			path: '/chongwushangcheng',
			name: '宠物商城',
			component: chongwushangcheng
		}
		,{
			path: '/forum',
			name: '我的发布',
			component: forum
		}
		,{
			path: '/discussyuyuechuli',
			name: '预约处理评论-评论',
			component: discussyuyuechuli
		}
		,{
			path: '/chongwuleixing',
			name: '宠物类型',
			component: chongwuleixing
		}
		,{
			path: '/fankuiyujianyi',
			name: '反馈与建议',
			component: fankuiyujianyi
		}
		,{
			path: '/chat',
			name: '客服聊天',
			component: chat
		}
		,{
			path: '/yonghu',
			name: '用户',
			component: yonghu
		}
		,{
			path: '/systemNotice',
			name: '系统公告',
			component: systemNotice
		}
		,{
			path: '/orders',
			name: '订单管理',
			component: orders
		}
		,{
			path: '/discusschongwushangpin',
			name: '宠物商品评论-评论',
			component: discusschongwushangpin
		}
		,{
			path: '/config',
			name: '轮播图',
			component: config
		}
		,{
			path: '/shangpinleixing',
			name: '商品类型',
			component: shangpinleixing
		}
		,{
			path: '/jiyangjilu',
			name: '寄养记录',
			component: jiyangjilu
		}
		]
	},
]

const router = createRouter({
	history: createWebHashHistory(process.env.BASE_URL),
	routes
})

export default router
