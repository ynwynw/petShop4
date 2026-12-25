const config = {
    get() {
        return {
            url : process.env.VUE_APP_BASE_API_URL + process.env.VUE_APP_BASE_API + '/',
            name: process.env.VUE_APP_BASE_API,
			menuList:[
				{
					name: '宠物商品管理',
					icon: '',
					child:[

						{
							name:'宠物商品',
							url:'/index/chongwushangpinList'
						},
					]
				},
				{
					name: '宠物商城管理',
					icon: '',
					child:[

						{
							name:'宠物商城',
							url:'/index/chongwushangchengList'
						},
					]
				},
				{
					name: '宠物信息',
					icon: 'icon-common26',
					child:[

						{
							name:'宠物信息',
							url:'/index/chongwuxinxiList'
						},
					]
				},
				{
					name: '论坛交流',
					icon: '',
					child:[

						{
							name:'论坛交流',
							url:'/index/forumList'
						},
					]
				},
			]
        }
    },
    getProjectName(){
        return {
            projectName: "基于SpringBoot的爱宠宠物店系统"
        } 
    }
}
export default config
