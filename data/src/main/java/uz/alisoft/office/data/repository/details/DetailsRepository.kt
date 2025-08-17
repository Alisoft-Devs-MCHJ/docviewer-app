/*
 * Copyright 2023 Yatik
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uz.alisoft.office.data.repository.details

import uz.alisoft.office.data.models.UrlPreviewData
import uz.alisoft.office.data.models.food.Product
import uz.alisoft.office.data.utils.Resource
import kotlinx.coroutines.flow.Flow

interface DetailsRepository {

    suspend fun getUrlInfo(url: String): Flow<Resource<UrlPreviewData>>
    suspend fun getFoodDetails(barcode: String): Flow<Resource<Product>>

}