<template>
	<div class="work-container">
		<uni-section title="菜单列表" type="line"></uni-section>
		<view class="grid-body">
		  <uni-grid :column="4" :showBorder="false">
		    <uni-grid-item v-for="(item,key) in menulist" :key="key">
		      <view class="grid-item-box">
		        <uni-icons type="person-filled" size="30"></uni-icons>
		        <text class="text">{{item.meta.title}}</text>
		      </view>
		    </uni-grid-item>
		  </uni-grid>
		</view>
	</div>
</template>

<script>
import { getMenuinfoByParentId } from "@/api/system/menu.js";
  export default {
    data() {
      return {
        current: 0,
        swiperDotIndex: 0,
        data: [{
            image: '/static/images/banner/banner01.jpg'
          },
          {
            image: '/static/images/banner/banner02.jpg'
          },
          {
            image: '/static/images/banner/banner03.jpg'
          }
        ],
		menulist:[]
      }
    },
	onLoad(option) {
	    // 页面加载时请求接口
	    this.fetchData(option);
	  },
    methods: {
	  fetchData(option){
		this.loading = true
		getMenuinfoByParentId(option.id).then(response => {
			this.menulist = response.data
			this.loading = false
		})
	  },
      clickBannerItem(item) {
        console.info(item)
      },
      changeSwiper(e) {
        this.current = e.detail.current
      },
      changeGrid(e) {
        // this.$modal.showToast('模块建设中~')
		this.$tab.navigateTo('/pages/system/menu/index')
      }
    }
  }
</script>

<style lang="scss">
  /* #ifndef APP-NVUE */
  page {
    display: flex;
    flex-direction: column;
    box-sizing: border-box;
    background-color: #fff;
    min-height: 100%;
    height: auto;
  }

  view {
    font-size: 14px;
    line-height: inherit;
  }

  /* #endif */

  .text {
    text-align: center;
    font-size: 26rpx;
    margin-top: 10rpx;
  }

  .grid-item-box {
    flex: 1;
    /* #ifndef APP-NVUE */
    display: flex;
    /* #endif */
    flex-direction: column;
    align-items: center;
    justify-content: center;
    padding: 15px 0;
  }

  .uni-margin-wrap {
    width: 690rpx;
    width: 100%;
    ;
  }

  .swiper {
    height: 300rpx;
  }

  .swiper-box {
    height: 150px;
  }

  .swiper-item {
    /* #ifndef APP-NVUE */
    display: flex;
    /* #endif */
    flex-direction: column;
    justify-content: center;
    align-items: center;
    color: #fff;
    height: 300rpx;
    line-height: 300rpx;
  }

  @media screen and (min-width: 500px) {
    .uni-swiper-dot-box {
      width: 400px;
      /* #ifndef APP-NVUE */
      margin: 0 auto;
      /* #endif */
      margin-top: 8px;
    }

    .image {
      width: 100%;
    }
  }
</style>